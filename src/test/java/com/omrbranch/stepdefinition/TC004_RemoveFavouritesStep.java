package com.omrbranch.stepdefinition;

import java.util.ArrayList;
import java.util.List;

import org.junit.Assert;

import com.omrbranch.baseclass.BaseClass;
import com.omrbranch.endpoint.Endpoints;
import com.omrbranch.globaldata.GlobalDatas;
import com.omrbranch.payloadmanager.PayloadObjectManager;
import com.omrbranch.pojo.getemptyfavourites.GetEmptyFavourites_Output_Pojo;
import com.omrbranch.pojo.removeuserfavourites.RemoveUserFavourites_Output_Pojo;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;

public class TC004_RemoveFavouritesStep extends BaseClass {

	Response response;

	@Given("User sets bearer authorization for managing favourites")
	public void user_sets_bearer_authorization_for_managing_favourites() {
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

	@Given("User sets request body with saved variant ID to remove from favourites")
	public void user_sets_request_body_with_saved_variant_id_to_remove_from_favourites() {
		addPayload(PayloadObjectManager.getPayloadInstance().getFavouritesPayload().removeUserFavourites(
				GlobalDatas.getGlobalDatasInstance().getProductIdText(),
				GlobalDatas.getGlobalDatasInstance().getVariationIdText()));
	}

	@When("User sends {string} request to the RemoveFavourites endpoint")
	public void user_sends_request_to_the_remove_favourites_endpoint(String reqType) {
		response = getResponse(reqType, Endpoints.MANAGEUSERFAVOURITE);
		int statusCode = response.getStatusCode();
		GlobalDatas.getGlobalDatasInstance().setStatusCode(statusCode);
	}

	@Then("Verify the Remove product response message is {string}")
	public void verify_the_remove_product_response_message_is(String favExpRespMsg) {
		RemoveUserFavourites_Output_Pojo removeUserFavourites_Output_Pojo = response
				.as(RemoveUserFavourites_Output_Pojo.class);
		String favActRespMsg = removeUserFavourites_Output_Pojo.getMessage();
		System.out.println(favActRespMsg);
		Assert.assertEquals("Verify the Remove product response message", favExpRespMsg, favActRespMsg);
	}

	@Given("User sets bearer authorization for retrieving favourites")
	public void user_sets_bearer_authorization_for_retrieving_favourites() {
		initRestAssured();

		List<Header> lstHeader = new ArrayList<>();
		Header h1 = new Header("accept", "application/json");
		Header h2 = new Header("Authorization", "Bearer " + GlobalDatas.getGlobalDatasInstance().getLogtoken());
		lstHeader.add(h1);
		lstHeader.add(h2);
		Headers headers = new Headers(lstHeader);
		addHeaders(headers);
	}

	@When("User sends {string} request to the EmptyFavourites endpoint")
	public void user_sends_request_to_the_empty_favourites_endpoint(String reqType) {
		response = getResponse(reqType, Endpoints.GETUSERFAVOURITES);
		int statusCode = response.getStatusCode();
		GlobalDatas.getGlobalDatasInstance().setStatusCode(statusCode);
	}

	@Then("Verify the favourites list response message is {string}")
	public void verify_the_favourites_list_response_message_is(String empExpResMsg) {
		GetEmptyFavourites_Output_Pojo getEmptyFavourites_Output_Pojo = response
				.as(GetEmptyFavourites_Output_Pojo.class);
		String empActResMsg = getEmptyFavourites_Output_Pojo.getMessage();
		System.out.println(empActResMsg);
		Assert.assertEquals("Verify the favourites list response message", empExpResMsg, empActResMsg);
	}

}
