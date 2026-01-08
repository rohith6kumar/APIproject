package com.omrbranch.stepdefinition;

import java.util.ArrayList;
import java.util.List;

import org.junit.Assert;

import com.omrbranch.baseclass.BaseClass;
import com.omrbranch.endpoint.Endpoints;
import com.omrbranch.globaldata.GlobalDatas;
import com.omrbranch.payloadmanager.PayloadObjectManager;
import com.omrbranch.pojo.adduseraddress.AddUserAddress_Output_Pojo;
import com.omrbranch.pojo.citylist.CityList_Output_Pojo;
import com.omrbranch.pojo.deleteuseraddress.DeleteUserAddress_Output_Pojo;
import com.omrbranch.pojo.getuseraddress.GetUserAddress_Output_Pojo;
import com.omrbranch.pojo.statelist.Datum;
import com.omrbranch.pojo.statelist.StateList_Output_Pojo;
import com.omrbranch.pojo.updateuseraddress.UpdateUserAddress_Output_Pojo;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;

public class TC002_AddressStep extends BaseClass {

	Response response;

	@Given("User adds headers for StateList")
	public void user_adds_headers_for_state_list() {
		initRestAssured();
		addHeader("accept", "application/json");
	}

	@When("User sends {string} request to StateList endpoint")
	public void user_sends_request_to_state_list_endpoint(String reqType) {
		response = getResponse(reqType, Endpoints.STATELIST);
		int statusCode = response.getStatusCode();
		GlobalDatas.getGlobalDatasInstance().setStatusCode(statusCode);
	}

	@Then("User should verify the stateList response message matches {string} and save the state id")
	public void user_should_verify_the_state_list_response_message_matches_and_save_the_state_id(String expStateName) {
		StateList_Output_Pojo stateList_Output_Pojo = response.as(StateList_Output_Pojo.class);
		ArrayList<Datum> data = stateList_Output_Pojo.getData();
		for (Datum datum : data) {
			String stateName = datum.getName();
			if (stateName.equals("Tamil Nadu")) {
				int stateIdNum = datum.getId();
				GlobalDatas.getGlobalDatasInstance().setStateIdNum(stateIdNum);
				String stateIdText = String.valueOf(stateIdNum);
				GlobalDatas.getGlobalDatasInstance().setStateIdText(stateIdText);
				String actStateName = datum.getName();
				GlobalDatas.getGlobalDatasInstance().setActStateName(actStateName);
				break;
			}
		}
		Assert.assertEquals("Verify the stateList response message", expStateName,
				GlobalDatas.getGlobalDatasInstance().getActStateName());
	}

	@Given("User adds headers for CityList")
	public void user_adds_headers_for_city_list() {
		initRestAssured();

		List<Header> lstHeader = new ArrayList<>();
		Header h1 = new Header("accept", "application/json");
		Header h2 = new Header("Content-Type", "application/json");
		lstHeader.add(h1);
		lstHeader.add(h2);
		Headers headers = new Headers(lstHeader);
		addHeaders(headers);
	}

	@When("User adds request body with state id for city list")
	public void user_adds_request_body_with_state_id_for_city_list() {
		addPayload(PayloadObjectManager.getPayloadInstance().getAddressPayload()
				.addCityListPayload(GlobalDatas.getGlobalDatasInstance().getStateIdText()));
	}

	@When("User sends {string} request to CityList endpoint")
	public void user_sends_request_to_city_list_endpoint(String reqType) {
		response = getResponse(reqType, Endpoints.CITYLIST);
		int statusCode = response.getStatusCode();
		GlobalDatas.getGlobalDatasInstance().setStatusCode(statusCode);
	}

	@Then("User should verify the cityList response message matches {string} and save the city id")
	public void user_should_verify_the_city_list_response_message_matches_and_save_the_city_id(String expCityName) {
		CityList_Output_Pojo cityList_Output_Pojo = response.as(CityList_Output_Pojo.class);
		ArrayList<com.omrbranch.pojo.citylist.Datum> data = cityList_Output_Pojo.getData();
		for (com.omrbranch.pojo.citylist.Datum datum : data) {
			String cityName = datum.getName();
			if (cityName.equals("Yercaud")) {
				int cityIdNum = datum.getId();
				GlobalDatas.getGlobalDatasInstance().setCityIdNum(cityIdNum);
				String cityIdText = String.valueOf(cityIdNum);
				GlobalDatas.getGlobalDatasInstance().setCityIdText(cityIdText);
				String actCityName = datum.getName();
				GlobalDatas.getGlobalDatasInstance().setActCityName(actCityName);
				break;
			}
		}
		Assert.assertEquals("Verify the cityList response message", expCityName,
				GlobalDatas.getGlobalDatasInstance().getActCityName());
	}

	@Given("User adds headers and bearer authorization for accessing address endpoints")
	public void user_adds_headers_and_bearer_authorization_for_accessing_address_endpoints() {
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

	@When("User adds request body for add new address {string},{string},{string},{string},{string},{string},{string},{string},{string},{string}")
	public void user_adds_request_body_for_add_new_address(String first_name, String last_name, String mobile,
			String apartment, String state, String city, String country, String zipcode, String address,
			String address_type) {
		int countryCode = Integer.parseInt(country);
		addPayload(PayloadObjectManager.getPayloadInstance().getAddressPayload().addUserAddressPayload(first_name,
				last_name, mobile, apartment, GlobalDatas.getGlobalDatasInstance().getStateIdNum(), GlobalDatas.getGlobalDatasInstance().getCityIdNum(), countryCode, zipcode, address, address_type));

	}

	@Then("User sends {string} request to addUserAddress endpoint")
	public void user_sends_request_to_add_user_address_endpoint(String reqType) {
		response = getResponse(reqType, Endpoints.ADDUSERADDRESS);
		int statusCode = response.getStatusCode();
		GlobalDatas.getGlobalDatasInstance().setStatusCode(statusCode);
	}

	@Then("User should verify the addUserAddress response message matches {string} and save the address id")
	public void user_should_verify_the_add_user_address_response_message_matches_and_save_the_address_id(
			String expResMsg) {
		AddUserAddress_Output_Pojo addUserAddress_Output_Pojo = response.as(AddUserAddress_Output_Pojo.class);
		String actResMsg = addUserAddress_Output_Pojo.getMessage();
		Assert.assertEquals("Verify the addUserAddress response message", expResMsg, actResMsg);
		int address_id = addUserAddress_Output_Pojo.getAddress_id();
		GlobalDatas.getGlobalDatasInstance().setAddress_id(address_id);
		String addressIdText = String.valueOf(address_id);
		GlobalDatas.getGlobalDatasInstance().setAddressIdText(addressIdText);
	}

	@When("User adds request body to update address {string},{string},{string},{string},{string},{string},{string},{string},{string},{string}")
	public void user_adds_request_body_to_update_address(String first_name, String last_name, String mobile,
			String apartment, String state, String city, String country, String zipcode, String address,
			String address_type) {
		int countryCode = Integer.parseInt(country);
		addPayload(PayloadObjectManager.getPayloadInstance().getAddressPayload().updateUserAddressPayload(
				GlobalDatas.getGlobalDatasInstance().getAddressIdText(), first_name, last_name, mobile, apartment,
				GlobalDatas.getGlobalDatasInstance().getStateIdNum(),
				GlobalDatas.getGlobalDatasInstance().getCityIdNum(), countryCode, zipcode, address, address_type));
	}

	@When("User sends {string} request to updateUserAddress endpoint")

	public void user_sends_request_to_update_user_address_endpoint(String reqType) {
		response = getResponse(reqType, Endpoints.UPDATEUSERADDRESS);
		int statusCode = response.getStatusCode();
		GlobalDatas.getGlobalDatasInstance().setStatusCode(statusCode);
	}

	@Then("User should verify the updateUserAddress response message matches {string}")
	public void user_should_verify_the_update_user_address_response_message_matches(String expResMsg) {
		UpdateUserAddress_Output_Pojo updateUseraddress_Output_Pojo = response.as(UpdateUserAddress_Output_Pojo.class);
		String actResMsg = updateUseraddress_Output_Pojo.getMessage();
		Assert.assertEquals("Verify the updateUserAddress response message", expResMsg, actResMsg);
	}

	@Given("User adds headers and bearer authorization for accessing get address endpoints")
	public void user_adds_headers_and_bearer_authorization_for_accessing_get_address_endpoints() {
		initRestAssured();

		List<Header> lstHeader = new ArrayList<>();
		Header h1 = new Header("accept", "application/json");
		Header h2 = new Header("Authorization", "Bearer " + GlobalDatas.getGlobalDatasInstance().getLogtoken());
		lstHeader.add(h1);
		lstHeader.add(h2);
		Headers headers = new Headers(lstHeader);
		addHeaders(headers);
	}

	@When("User sends {string} request to GetUserAddress endpoint")
	public void user_sends_request_to_get_user_address_endpoint(String reqType) {
		response = getResponse(reqType, Endpoints.GETUSERADDRESS);
		int statusCode = response.getStatusCode();
		GlobalDatas.getGlobalDatasInstance().setStatusCode(statusCode);
	}

	@Then("User should verify the GetUserAddress response message matches {string}")
	public void user_should_verify_the_get_user_address_response_message_matches(String expResMsg) {
		GetUserAddress_Output_Pojo getUserAddress_Output_Pojo = response.as(GetUserAddress_Output_Pojo.class);
		String actResMsg = getUserAddress_Output_Pojo.getMessage();
		Assert.assertEquals("Verify the GetUserAddress response message", expResMsg, actResMsg);
	}

	@When("User adds request body with address id")
	public void user_adds_request_body_with_address_id() {
		addPayload(PayloadObjectManager.getPayloadInstance().getAddressPayload()
				.deleteAddressPayload(GlobalDatas.getGlobalDatasInstance().getAddressIdText()));
	}

	@When("User sends {string} request to DeleteAddress endpoint")
	public void user_sends_request_to_delete_address_endpoint(String reqType) {
		response = getResponse(reqType, Endpoints.DELETEADDRESS);
		int statusCode = response.getStatusCode();
		GlobalDatas.getGlobalDatasInstance().setStatusCode(statusCode);
	}

	@Then("User should verify the DeleteAddress response message matches {string}")
	public void user_should_verify_the_delete_address_response_message_matches(String expResMsg) {
		DeleteUserAddress_Output_Pojo deleteUserAddress_Output_Pojo = response.as(DeleteUserAddress_Output_Pojo.class);
		String actResMsg = deleteUserAddress_Output_Pojo.getMessage();
		Assert.assertEquals("Verify the DeleteAddress response message", expResMsg, actResMsg);
	}

}
