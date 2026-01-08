package com.omrbranch.stepdefinition;

import java.util.ArrayList;
import java.util.List;

import org.junit.Assert;

import com.omrbranch.baseclass.BaseClass;
import com.omrbranch.endpoint.Endpoints;
import com.omrbranch.globaldata.GlobalDatas;
import com.omrbranch.payloadmanager.PayloadObjectManager;
import com.omrbranch.pojo.adduserfavourites.ManageUserFavourites_Output_Pojo;
import com.omrbranch.pojo.categorylist.CategoryList_Output_Pojo;
import com.omrbranch.pojo.categorylist.ChildCatList;
import com.omrbranch.pojo.categorylist.Datum;
import com.omrbranch.pojo.getuserfavourites.GetUserFavourites_Output_Pojo;
import com.omrbranch.pojo.productlist.ProductList_Output_Pojo;
import com.omrbranch.pojo.productlist.Variation;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;

public class TC003_AddFavouritesStep extends BaseClass {

	Response response;
	static String categoryIdText;
	static int categoryId;
	static String variationIdText;
	static String productIdText;
	static String productName;
	static String specText;
	static String product;
	static String specification;

	@Given("User sets headers for category list")
	public void user_sets_headers_for_category_list() {
		initRestAssured();
		addHeader("accept", "application/json");
	}

	@When("User sends {string} request to the CategoryList endpoint")
	public void user_sends_request_to_the_category_list_endpoint(String reqType) {

		response = getResponse(reqType, Endpoints.CATEGORYLIST);
		int statusCode = response.getStatusCode();
		GlobalDatas.getGlobalDatasInstance().setStatusCode(statusCode);
	}

	@Then("User should verify the category response message is {string}")
	public void user_should_verify_the_category_response_message_is(String catExpResMsg) {
		CategoryList_Output_Pojo categoryList_Output_Pojo = response.as(CategoryList_Output_Pojo.class);
		String catActResMsg = categoryList_Output_Pojo.getMessage();
		Assert.assertEquals("Verify the category response message", catExpResMsg, catActResMsg);
	}

	@Then("User saves the category ID for main category {string} and subcategory {string}")
	public void user_saves_the_category_id_for_main_category_and_subcategory(String category, String subcategory) {
		CategoryList_Output_Pojo categoryList_Output_Pojo = response.as(CategoryList_Output_Pojo.class);
		ArrayList<Datum> data = categoryList_Output_Pojo.getData();
		for (Datum datum : data) {
			String categoryName = datum.getName();
			if (categoryName.equals(category)) {
				ArrayList<ChildCatList> child_cat_list = datum.getChild_cat_list();
				for (ChildCatList childCatList : child_cat_list) {
					String subcategoryName = childCatList.getName();
					if (subcategoryName.equals(subcategory)) {
						categoryId = childCatList.getId();
						GlobalDatas.getGlobalDatasInstance().setCategoryId(categoryId);
						categoryIdText = String.valueOf(categoryId);
						GlobalDatas.getGlobalDatasInstance().setCategoryIdText(categoryIdText);
						System.out.println("Category Id: " + categoryIdText);
						break;
					}
				}
			}
		}
	}

	@Given("User sets headers for product list")
	public void user_sets_headers_for_product_list() {
		initRestAssured();

		List<Header> lstHeader = new ArrayList<>();
		Header h1 = new Header("accept", "application/json");
		Header h2 = new Header("Content-Type", "application/json");
		lstHeader.add(h1);
		lstHeader.add(h2);
		Headers headers = new Headers(lstHeader);
		addHeaders(headers);
	}

	@Given("User sets request body with saved category ID and page number {string}")
	public void user_sets_request_body_with_saved_category_id_and_page_number(String pgNoTxt) {
		addPayload(PayloadObjectManager.getPayloadInstance().getFavouritesPayload().productListPayload(categoryIdText,
				pgNoTxt));
	}

	@When("User sends {string} request to the ProductList endpoint")
	public void user_sends_request_to_the_product_list_endpoint(String reqType) {
		response = getResponse(reqType, Endpoints.PRODUCTLIST);
		int statusCode = response.getStatusCode();
		GlobalDatas.getGlobalDatasInstance().setStatusCode(statusCode);
	}

	@Then("User should verify the product response message is {string}")
	public void user_should_verify_the_product_response_message_is(String proExpResMsg) {
		ProductList_Output_Pojo productList_Output_Pojo = response.as(ProductList_Output_Pojo.class);
		String proActResMsg = productList_Output_Pojo.getMessage();
		Assert.assertEquals("Verify the product response message", proExpResMsg, proActResMsg);
	}

	@Then("User saves the variant ID of product {string}")
	public void user_saves_the_variant_id_of_product(String product) {
		ProductList_Output_Pojo productList_Output_Pojo = response.as(ProductList_Output_Pojo.class);
		ArrayList<com.omrbranch.pojo.productlist.Datum> data = productList_Output_Pojo.getData();
		for (com.omrbranch.pojo.productlist.Datum datum : data) {
			productName = datum.getName();
			GlobalDatas.getGlobalDatasInstance().setProductName(productName);
			if (productName.equals(product)) {
				ArrayList<Variation> variations = datum.getVariations();
				for (Variation variation : variations) {
					int variationId = variation.getId();
					variationIdText = String.valueOf(variationId);
					GlobalDatas.getGlobalDatasInstance().setVariationIdText(variationIdText);
					System.out.println("Variation Id: " + variationIdText);
					int product_id = variation.getProduct_id();
					productIdText = String.valueOf(product_id);
					GlobalDatas.getGlobalDatasInstance().setProductIdText(productIdText);
					System.out.println("Product Id: " + productIdText);
					break;
				}
			}
		}
	}

	@Then("User should verify the specification is {string}")
	public void user_should_verify_the_specification_is(String specification) {
		ProductList_Output_Pojo productList_Output_Pojo = response.as(ProductList_Output_Pojo.class);
		ArrayList<com.omrbranch.pojo.productlist.Datum> data = productList_Output_Pojo.getData();
		for (com.omrbranch.pojo.productlist.Datum datum : data) {
			productName = datum.getName();
			if (productName.equals(product)) {
				ArrayList<Variation> variations = datum.getVariations();
				for (Variation variation : variations) {
					String specifications = variation.getSpecifications();
					if (specifications.equals(specification)) {
						specText = variation.getSpecifications();
						Assert.assertEquals("verify the specification", specification, specText);
						break;
					}
				}
			}
		}

	}

	@Given("User sets bearer authorization using the saved logtoken for favourites")
	public void user_sets_bearer_authorization_using_the_saved_logtoken_for_favourites() {
		initRestAssured();

		List<Header> lstHeader = new ArrayList<>();
		Header h1 = new Header("accept", "application/json");
		Header h2 = new Header("Authorization", "Bearer " + GlobalDatas.getGlobalDatasInstance().getLogtoken());
		Header h3 = new Header("Content-Type", "application/json");
		lstHeader.add(h1);
		lstHeader.add(h2);
		lstHeader.add(h3);
		Headers headers = new Headers(lstHeader);
		addHeaders(headers);
	}

	@Given("User sets request body with saved variant ID to add to favourites")
	public void user_sets_request_body_with_saved_variant_id_to_add_to_favourites() {
		addPayload(PayloadObjectManager.getPayloadInstance().getFavouritesPayload()
				.manageUserFavouritesPayload(productIdText, variationIdText));
	}

	@When("User sends {string} request to the ManageFavourites endpoint")
	public void user_sends_request_to_the_manage_favourites_endpoint(String reqType) {
		response = getResponse(reqType, Endpoints.MANAGEUSERFAVOURITE);
		int statusCode = response.getStatusCode();
		GlobalDatas.getGlobalDatasInstance().setStatusCode(statusCode);
	}

	@Then("User should verify the favourites response message is  {string}")
	public void user_should_verify_the_favourites_response_message_is(String favExpRespMsg) {
		ManageUserFavourites_Output_Pojo manageUserFavourites_Output_Pojo = response
				.as(ManageUserFavourites_Output_Pojo.class);
		String favActRespMsg = manageUserFavourites_Output_Pojo.getMessage();
		System.out.println(favActRespMsg);
		Assert.assertEquals("Verify the favourites response message", favExpRespMsg, favActRespMsg);

	}

	@When("User sends {string} request to the GetFavourites endpoint")
	public void user_sends_request_to_the_get_favourites_endpoint(String reqType) {
		response = getResponse(reqType, Endpoints.GETUSERFAVOURITES);
		int statusCode = response.getStatusCode();
		GlobalDatas.getGlobalDatasInstance().setStatusCode(statusCode);
	}

	@Then("User should verify the favourites list response message is {string}")
	public void user_should_verify_the_favourites_list_response_message_is(String favlstExpRespMsg) {
		GetUserFavourites_Output_Pojo getUserFavourites_Output_Pojo = response.as(GetUserFavourites_Output_Pojo.class);
		String favlstActRespMsg = getUserFavourites_Output_Pojo.getMessage();
		System.out.println(favlstActRespMsg);
		Assert.assertEquals("Verify the favourites list response message", favlstExpRespMsg, favlstActRespMsg);
	}

}
