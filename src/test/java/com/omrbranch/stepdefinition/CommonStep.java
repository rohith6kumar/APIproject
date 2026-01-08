package com.omrbranch.stepdefinition;

import org.junit.Assert;

import com.omrbranch.baseclass.BaseClass;
import com.omrbranch.globaldata.GlobalDatas;

import io.cucumber.java.en.Then;

public class CommonStep extends BaseClass {

	@Then("User should verify the status code is {int}")
	public void user_should_verify_the_status_code_is(int expStatusCode) {
		
		int actstatusCode = GlobalDatas.getGlobalDatasInstance().getStatusCode();
		Assert.assertEquals("verify status Code", expStatusCode, actstatusCode);
		
	}
//	
//	
//	@Then("Verify the response message is {string}")
//	public void verify_the_response_message_is(String string) {
//
//	}

	
}
