package com.omrbranch.stepdefinition;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import org.junit.Assert;

import com.omrbranch.baseclass.BaseClass;
import com.omrbranch.endpoint.Endpoints;
import com.omrbranch.globaldata.GlobalDatas;
import com.omrbranch.pojo.changeprofilepic.ChangeProfilePic_Output_Pojo;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;

public class TC006_ChangeProfilePic extends BaseClass {
	
	Response response;
	
	@Given("User sets bearer authorization using the saved logtoken for profile picture endpoint")
	public void user_sets_bearer_authorization_using_the_saved_logtoken_for_profile_picture_endpoint() {
		initRestAssured();
		
		List<Header> lstHeader = new ArrayList<>();
		Header h1 = new Header("accept", "application/json");
		Header h2 = new Header("Authorization", "Bearer " + GlobalDatas.getGlobalDatasInstance().getLogtoken());
		Header h3 = new Header("Content-Type", "multipart/form-data");
		lstHeader.add(h1);
		lstHeader.add(h2);
		lstHeader.add(h3);
		Headers headers = new Headers(lstHeader);
		addHeaders(headers);
	}

	@Given("User sets multipart request body with valid image file for profile update")
	public void user_sets_multipart_request_body_with_valid_image_file_for_profile_update() {
		addMultiPart("profile_picture", new File("C:\\Users\\kumar\\Downloads\\black logo.png"));
	}

	@When("User sends {string} request to the ChangeProfile endpoint")
	public void user_sends_request_to_the_change_profile_endpoint(String reqType) {
		response = getResponse(reqType, Endpoints.CHANGEPROFILEPIC);
		int statusCode = response.getStatusCode();
		GlobalDatas.getGlobalDatasInstance().setStatusCode(statusCode);
	}

	@Then("User should verify the profile pic response message is {string}")
	public void user_should_verify_the_profile_pic_response_message_is(String picExpMsg) {
		ChangeProfilePic_Output_Pojo changeProfilePic_Output_Pojo = response.as(ChangeProfilePic_Output_Pojo.class);
		String picActMsg = changeProfilePic_Output_Pojo.getMessage();
		System.out.println(picActMsg);
		Assert.assertEquals("User should verify the profile pic response message", picExpMsg, picActMsg);
	}

}
