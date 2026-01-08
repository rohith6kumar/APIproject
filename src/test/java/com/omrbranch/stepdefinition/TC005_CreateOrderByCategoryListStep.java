package com.omrbranch.stepdefinition;

import java.util.ArrayList;
import java.util.List;

import org.junit.Assert;

import com.omrbranch.baseclass.BaseClass;
import com.omrbranch.endpoint.Endpoints;
import com.omrbranch.globaldata.GlobalDatas;
import com.omrbranch.payloadmanager.PayloadObjectManager;
import com.omrbranch.pojo.addtocart.AddToCart_Output_Pojo;
import com.omrbranch.pojo.adduseraddress.AddUserAddress_Output_Pojo;
import com.omrbranch.pojo.categorylist.CategoryList_Output_Pojo;
import com.omrbranch.pojo.categorylist.ChildCatList;
import com.omrbranch.pojo.categorylist.Datum;
import com.omrbranch.pojo.clearcart.ClearCart_Output_Pojo;
import com.omrbranch.pojo.createorder.CreateOrder_Output_Pojo;
import com.omrbranch.pojo.getcartitems.GetCartItems_Output_Pojo;
import com.omrbranch.pojo.productlist.ProductList_Output_Pojo;
import com.omrbranch.pojo.productlist.Variation;
import com.omrbranch.pojo.setaddress.SetAddress_Output_Pojo;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;

public class TC005_CreateOrderByCategoryListStep extends BaseClass {

	Response response;
	String logtoken;
	static String categoryIdText;
	static int categoryId;
	static String variationIdText;
	static String productIdText;
	static String productName;
	static String product;
	static String specification;
	static int cart_id;
	static String cartIdText;
	static int address_id;
	static String addressIdText;
	static int orderNo;
	static String orderNoText;
	static int order_id;
	static String orderIdText;

	@Given("User sets bearer authorization for ClearCart endpoint")
	public void user_sets_bearer_authorization_for_clear_cart_endpoint() {

		initRestAssured();

		List<Header> lstHeader = new ArrayList<>();
		Header h1 = new Header("accept", "application/json");
		Header h2 = new Header("Authorization", "Bearer " + GlobalDatas.getGlobalDatasInstance().getLogtoken());
		lstHeader.add(h1);
		lstHeader.add(h2);
		Headers headers = new Headers(lstHeader);
		addHeaders(headers);
	}

	@When("User sends {string} request to the ClearCart endpoint")
	public void user_sends_request_to_the_clear_cart_endpoint(String reqType) {
		response = getResponse(reqType, Endpoints.CLEARCART);
		int statusCode = response.getStatusCode();
		GlobalDatas.getGlobalDatasInstance().setStatusCode(statusCode);
	}

	@Then("Verify the cart response message is {string}")
	public void verify_the_cart_response_message_is(String CartExpResMsg) {
		ClearCart_Output_Pojo clearCart_Output_Pojo = response.as(ClearCart_Output_Pojo.class);
		String CartActResMsg = clearCart_Output_Pojo.getMessage();
		System.out.println(CartActResMsg);
		Assert.assertEquals("Verify the cart response message", CartExpResMsg, CartActResMsg);
	}

	@Given("User sets headers for CategoryList")
	public void user_sets_headers_for_category_list() {
		initRestAssured();
		addHeader("accept", "application/json");
	}

	@When("User sends {string} request to the CategoryList endpoint for response")
	public void user_sends_request_to_the_category_list_endpoint_for_response(String reqType) {
		response = getResponse(reqType, Endpoints.CATEGORYLIST);
		int statusCode = response.getStatusCode();
		GlobalDatas.getGlobalDatasInstance().setStatusCode(statusCode);
	}

	@Then("Verify the category response message is {string}")
	public void verify_the_category_response_message_is(String catExpResMsg) {
		CategoryList_Output_Pojo categoryList_Output_Pojo = response.as(CategoryList_Output_Pojo.class);
		String catActResMsg = categoryList_Output_Pojo.getMessage();
		Assert.assertEquals("Verify the category response message", catExpResMsg, catActResMsg);
	}

	@Then("Save the category ID for main category {string} and subcategory {string}")
	public void save_the_category_id_for_main_category_and_subcategory(String category, String subcategory) {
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

	@Given("User sets headers for ProductList")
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

	@When("User sets request body with category ID and page no {string}")
	public void user_sets_request_body_with_category_id_and_page_no(String pgNoTxt) {
		addPayload(PayloadObjectManager.getPayloadInstance().getFavouritesPayload().productListPayload(categoryIdText,
				pgNoTxt));
	}

	@When("User sends {string} request to the ProductList endpoint for response")
	public void user_sends_request_to_the_product_list_endpoint_for_response(String reqType) {
		response = getResponse(reqType, Endpoints.PRODUCTLIST);
		int statusCode = response.getStatusCode();
		GlobalDatas.getGlobalDatasInstance().setStatusCode(statusCode);
	}

	@Then("Verify the response contains product {string}")
	public void verify_the_response_contains_product(String ExpProdName) {
		ProductList_Output_Pojo productList_Output_Pojo = response.as(ProductList_Output_Pojo.class);
		ArrayList<com.omrbranch.pojo.productlist.Datum> data = productList_Output_Pojo.getData();
		for (com.omrbranch.pojo.productlist.Datum datum : data) {
			productName = datum.getName();
			GlobalDatas.getGlobalDatasInstance().setProductName(productName);
			if (productName.equals(product)) {
				String ActProdName = datum.getName();
				System.out.println(ActProdName);
				Assert.assertEquals("Verify the response contains product", ExpProdName, ActProdName);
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

	@Then("Save the variant ID with specification {string}")
	public void save_the_variant_id_with_specification(String specification) {
		ProductList_Output_Pojo productList_Output_Pojo = response.as(ProductList_Output_Pojo.class);
		ArrayList<com.omrbranch.pojo.productlist.Datum> data = productList_Output_Pojo.getData();
		for (com.omrbranch.pojo.productlist.Datum datum : data) {
			productName = datum.getName();
			if (productName.equals(product)) {
				ArrayList<Variation> variations = datum.getVariations();
				for (Variation variation : variations) {
					String specifications = variation.getSpecifications();
					if (specifications.equals(specification)) {
						int variationId = variation.getId();
						System.out.println(variationId);
						variationIdText = String.valueOf(variationId);
						break;
					}
				}
			}
		}
	}

	@Given("User sets bearer authorization for AddToCart endpoint")
	public void user_sets_bearer_authorization_for_add_to_cart_endpoint() {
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

	@When("User sets request body using saved variant ID")
	public void user_sets_request_body_using_saved_variant_id() {
		addPayload(PayloadObjectManager.getPayloadInstance().getCreateOrderPayload().addToCart(GlobalDatas.getGlobalDatasInstance().getProductIdText(),
				GlobalDatas.getGlobalDatasInstance().getVariationIdText(), "plus"));
	}

	@When("User sends {string} request to the AddToCart endpoint")
	public void user_sends_request_to_the_add_to_cart_endpoint(String reqType) {
		response = getResponse(reqType, Endpoints.ADDTOCART);
		int statusCode = response.getStatusCode();
		GlobalDatas.getGlobalDatasInstance().setStatusCode(statusCode);
	}

	@Then("Verify the addcart response message is {string}")
	public void verify_the_addcart_response_message_is(String addCartExpMsg) {
		AddToCart_Output_Pojo addToCart_Output_Pojo = response.as(AddToCart_Output_Pojo.class);
		String addCartActMsg = addToCart_Output_Pojo.getMessage();
		System.out.println(addCartActMsg);
		Assert.assertEquals("Verify the addcart response message", addCartExpMsg, addCartActMsg);
	}

	@Given("User sets bearer authorization for GetCart endpoint")
	public void user_sets_bearer_authorization_for_get_cart_endpoint() {
		initRestAssured();

		List<Header> lstHeader = new ArrayList<>();
		Header h1 = new Header("accept", "application/json");
		Header h2 = new Header("Authorization", "Bearer " + GlobalDatas.getGlobalDatasInstance().getLogtoken());
		lstHeader.add(h1);
		lstHeader.add(h2);
		Headers headers = new Headers(lstHeader);
		addHeaders(headers);
	}

	@When("User sends {string} request to the GetCart endpoint")
	public void user_sends_request_to_the_get_cart_endpoint(String reqType) {
		response = getResponse(reqType, Endpoints.GETCARTITEMS);
		int statusCode = response.getStatusCode();
		GlobalDatas.getGlobalDatasInstance().setStatusCode(statusCode);
	}

	@Then("Verify the getcart response message is {string}")
	public void verify_the_getcart_response_message_is(String getCartExpMsg) {
		GetCartItems_Output_Pojo getCartItems_Output_Pojo = response.as(GetCartItems_Output_Pojo.class);
		String getCartActMsg = getCartItems_Output_Pojo.getMessage();
		System.out.println(getCartActMsg);
		Assert.assertEquals("Verify the response message", getCartExpMsg, getCartActMsg);
	}

	@Then("Save the cart ID")
	public void save_the_cart_id() {
		GetCartItems_Output_Pojo getCartItems_Output_Pojo = response.as(GetCartItems_Output_Pojo.class);
		ArrayList<com.omrbranch.pojo.getcartitems.Datum> data = getCartItems_Output_Pojo.getData();
		for (com.omrbranch.pojo.getcartitems.Datum datum : data) {
			cart_id = datum.getCart_id();
			cartIdText = String.valueOf(cart_id);
			GlobalDatas.getGlobalDatasInstance().setCartIdText(cartIdText);
		}
	}

	@Given("User sets bearer authorization for Address endpoint")
	public void user_sets_bearer_authorization_for_address_endpoint() {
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

	@When("User sets request body to add address {string}, {string}, {string}, {string}, {string}, {string}, {string}, {string}, {string}, {string}")
	public void user_sets_request_body_to_add_address(String first_name, String last_name, String mobile,
			String apartment, String state, String city, String country, String zipcode, String address,
			String address_type) {
		int countryCode = Integer.parseInt(country);
		addPayload(PayloadObjectManager.getPayloadInstance().getAddressPayload().addUserAddressPayload(first_name,
				last_name, mobile, apartment, GlobalDatas.getGlobalDatasInstance().getStateIdNum(),
				GlobalDatas.getGlobalDatasInstance().getCityIdNum(), countryCode, zipcode, address, address_type));
	}

	@When("User sends {string} request to the AddUserAddress endpoint")
	public void user_sends_request_to_the_add_user_address_endpoint(String reqType) {
		response = getResponse(reqType, Endpoints.ADDUSERADDRESS);
		int statusCode = response.getStatusCode();
		GlobalDatas.getGlobalDatasInstance().setStatusCode(statusCode);
	}

	@Then("Verify the address response message is {string}")
	public void verify_the_address_response_message_is(String expResMsg) {
		AddUserAddress_Output_Pojo addUserAddress_Output_Pojo = response.as(AddUserAddress_Output_Pojo.class);
		String actResMsg = addUserAddress_Output_Pojo.getMessage();
		Assert.assertEquals("Verify the address response message", expResMsg, actResMsg);
	}

	@Then("Save the address ID")
	public void save_the_address_id() {
		AddUserAddress_Output_Pojo addUserAddress_Output_Pojo = response.as(AddUserAddress_Output_Pojo.class);
		address_id = addUserAddress_Output_Pojo.getAddress_id();
		GlobalDatas.getGlobalDatasInstance().setAddress_id(address_id);
		addressIdText = String.valueOf(address_id);
		GlobalDatas.getGlobalDatasInstance().setAddressIdText(addressIdText);
	}

	@Given("User sets bearer authorization for SetAddress endpoint")
	public void user_sets_bearer_authorization_for_set_address_endpoint() {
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

	@When("User sets request body with saved address ID and cart ID")
	public void user_sets_request_body_with_saved_address_id_and_cart_id() {
		addPayload(PayloadObjectManager.getPayloadInstance().getAddressPayload().setUserAddressPayload(addressIdText,
				cartIdText));
	}

	@When("User sends {string} request to the SetAddress endpoint")
	public void user_sends_request_to_the_set_address_endpoint(String reqType) {
		response = getResponse(reqType, Endpoints.SETADDRESS);
		int statusCode = response.getStatusCode();
		GlobalDatas.getGlobalDatasInstance().setStatusCode(statusCode);
	}

	@Then("Verify the setaddress response message is {string}")
	public void verify_the_setaddress_response_message_is(String setAddExpMsg) {
		SetAddress_Output_Pojo setAddress_Output_Pojo = response.as(SetAddress_Output_Pojo.class);
		String setAddActMsg = setAddress_Output_Pojo.getMessage();
		System.out.println(setAddActMsg);
		Assert.assertEquals("Verify the setaddress response message", setAddExpMsg, setAddActMsg);
	}

	@Given("User sets bearer authorization for CreateOrder endpoint")
	public void user_sets_bearer_authorization_for_create_order_endpoint() {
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

	@When("User sets request body to create order with {string}, {string}, {string}, {string}, {string}, {string}")
	public void user_sets_request_body_to_create_order_with(String payment_method, String card_no, String card_type,
			String year, String month, String cvv) {
		addPayload(PayloadObjectManager.getPayloadInstance().getCreateOrderPayload().createOrder(payment_method, card_no,
				card_type, year, month, cvv));
	}

	@When("User sends {string} request to the CreateOrder endpoint")
	public void user_sends_request_to_the_create_order_endpoint(String reqType) {
		response = getResponse(reqType, Endpoints.CREATEORDER);
		int statusCode = response.getStatusCode();
		GlobalDatas.getGlobalDatasInstance().setStatusCode(statusCode);
	}

	@Then("Verify the create order response message is {string} and save the order id")
	public void verify_the_create_order_response_message_is_and_save_the_order_id(String ordExpMsg) {
		CreateOrder_Output_Pojo createOrder_Output_Pojo = response.as(CreateOrder_Output_Pojo.class);
		String ordActMsg = createOrder_Output_Pojo.getMessage();
		System.out.println(ordActMsg);
		Assert.assertEquals("Verify the create order response message", ordExpMsg, ordActMsg);
		com.omrbranch.pojo.createorder.Datum data = createOrder_Output_Pojo.getData();
		order_id = createOrder_Output_Pojo.getOrder_id();
		orderIdText = String.valueOf(order_id);
		System.out.println("Order Id : " + orderIdText);
		orderNo = data.getOrder_no();
		orderNoText = String.valueOf(orderNo);
		System.out.println("Order No : " + orderNoText);
	}

}
