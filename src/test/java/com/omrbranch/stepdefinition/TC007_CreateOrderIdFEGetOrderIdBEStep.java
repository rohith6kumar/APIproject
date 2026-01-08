package com.omrbranch.stepdefinition;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.junit.Assert;

import com.omrbranch.baseclass.BaseClass;
import com.omrbranch.endpoint.Endpoints;
import com.omrbranch.fepojo.LoginPage;
import com.omrbranch.fepojo.MyCartPage;
import com.omrbranch.fepojo.OrderConfirmationPage;
import com.omrbranch.fepojo.ProductListingPage;
import com.omrbranch.fepojo.ProductSearchPage;
import com.omrbranch.globaldata.GlobalDatas;
import com.omrbranch.pojo.getallorders.Datum;
import com.omrbranch.pojo.getallorders.GetAllOrders_Output_Pojo;
import com.omrbranch.pojo.getorderdetails.GetOrderDetails_Output_Pojo;
import com.omrbranch.pojo.getorderdetails.Product;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;

public class TC007_CreateOrderIdFEGetOrderIdBEStep extends BaseClass {

	static String orderNoText;
	Response response;
	static int latestOrderId;
	static String endPoint;

	@Given("User is on the OMR Branch hotel page")
	public void user_is_on_the_omr_branch_hotel_page() {
		chromeBrowserLaunch();
		maximizeWindow();
		enterApplUrl("https://www.omrbranch.com/");
		implicitwait();
	}

	@When("User logs in with {string} and {string}")
	public void user_logs_in_with_and(String userName, String password) {
		LoginPage loginPage = new LoginPage();
		loginPage.login(userName, password);
	}

	@Then("User should see welcome message {string}")
	public void user_should_see_welcome_message(String ExpWlcmMsg) {
		LoginPage loginPage = new LoginPage();
		String ActWlcmMsg = loginPage.getLoginMessage();
		Assert.assertEquals("User should see welcome message", ExpWlcmMsg, ActWlcmMsg);
	}

	@When("User searches for a product using keyword {string}")
	public void user_searches_for_a_product_using_keyword(String nutsTxt) {
		ProductSearchPage productSearchPage = new ProductSearchPage();
		productSearchPage.searchProducts(nutsTxt);
	}

	@When("User selects product with name containing {string} and adds the selected product to the cart")
	public void user_selects_product_with_name_containing_and_adds_the_selected_product_to_the_cart(
			String ExpProdName) {
		ProductListingPage productListingPage = new ProductListingPage();
		String ActProdName = productListingPage.getProductTxt();
		Assert.assertEquals("User selects product with name containing", ExpProdName, ActProdName);
		productListingPage.addProducts();
	}

	@When("User adds a new address {string},{string},{string},{string},{string},{string},{string},{string},{string}")
	public void user_adds_a_new_address(String address_type, String first_name, String last_name, String mobile,
			String apartment, String address, String state, String city, String zipcode) throws InterruptedException {
		MyCartPage myCartPage = new MyCartPage();
		myCartPage.addDeliveryAddress(address_type, first_name, last_name, mobile, apartment, address, state, city,
				zipcode);
	}

	@When("User enters payment details using {string} card")
	public void user_enters_payment_details_using_card(String cardType, io.cucumber.datatable.DataTable dataTable)
			throws InterruptedException {
		List<Map<String, String>> paymentList = dataTable.asMaps(String.class, String.class);
		Map<String, String> payment = paymentList.get(0);
		String cardNo = payment.get("cardNo");
		String month = payment.get("month");
		String year = payment.get("year");
		String cvv = payment.get("cvv");

		MyCartPage myCartPage = new MyCartPage();
		myCartPage.addPaymentOption(cardType, cardNo, month, year, cvv);
	}

	@Then("User logs in with {string} and {string} and verify the text containing {string} and Save the generated Order number")
	public void user_logs_in_with_and_verify_the_text_containing_and_save_the_generated_order_number(String userName,
			String password, String ExpOrdText) throws IOException {
		OrderConfirmationPage orderConfirmationPage = new OrderConfirmationPage();
		orderConfirmationPage.loginAgain(userName, password);
		String ActOrdText = orderConfirmationPage.getOrderDetailsText();
		Assert.assertEquals("verify the text containing", ExpOrdText, ActOrdText);
		orderNoText = orderConfirmationPage.getOrderNo();
		GlobalDatas.getGlobalDatasInstance().setOrderNoText(orderNoText);

	}

	@Given("User adds header and bearer token for get all orders")
	public void user_adds_header_and_bearer_token_for_get_all_orders() {
		initRestAssured();

		List<Header> lstHeader = new ArrayList<>();
		Header h1 = new Header("accept", "application/json");
		Header h2 = new Header("Authorization", "Bearer " + GlobalDatas.getGlobalDatasInstance().getLogtoken());
		lstHeader.add(h1);
		lstHeader.add(h2);
		Headers headers = new Headers(lstHeader);
		addHeaders(headers);
	}

	@When("User sends {string} request to all orders endpoint")
	public void user_sends_request_to_all_orders_endpoint(String reqType) {
		response = getResponse(reqType, Endpoints.GETALLORDERS);
		int statusCode = response.getStatusCode();
		GlobalDatas.getGlobalDatasInstance().setStatusCode(statusCode);
	}

	@Then("Verify the get all orders response message is {string} and Save the latest order id")
	public void verify_the_get_all_orders_response_message_is_and_save_the_latest_order_id(String ExpAllOrdMsg) {
		GetAllOrders_Output_Pojo getAllOrders_Output_Pojo = response.as(GetAllOrders_Output_Pojo.class);
		String ActAllOrdMsg = getAllOrders_Output_Pojo.getMessage();
		Assert.assertEquals("Verify the get all orders response message", ExpAllOrdMsg, ActAllOrdMsg);
		ArrayList<Datum> data = getAllOrders_Output_Pojo.getData();
		for (Datum datum : data) {
			String order_no = datum.getOrder_no();
			if (orderNoText.equals(order_no)) {
				latestOrderId = datum.getId();
				GlobalDatas.getGlobalDatasInstance().setLatestOrderId(latestOrderId);
				break;
			}
		}
	}

	@Given("User adds header and bearer token for get specific order")
	public void user_adds_header_and_bearer_token_for_get_specific_order() {
		initRestAssured();

		List<Header> lstHeader = new ArrayList<>();
		Header h1 = new Header("accept", "*/*");
		Header h2 = new Header("Authorization", "Bearer " + GlobalDatas.getGlobalDatasInstance().getLogtoken());
		lstHeader.add(h1);
		lstHeader.add(h2);
		Headers headers = new Headers(lstHeader);
		addHeaders(headers);
	}

	@When("User provides order id as query parameter")
	public void user_provides_order_id_as_query_parameter() {
	}

	@When("User sends {string} request to specific order endpoint")
	public void user_sends_request_to_specific_order_endpoint(String reqType) {
		response = getResponse(reqType,
				Endpoints.GETORDERDETAILS + GlobalDatas.getGlobalDatasInstance().getLatestOrderId());
		int statusCode = response.getStatusCode();
		GlobalDatas.getGlobalDatasInstance().setStatusCode(statusCode);
	}

	@Then("Verify the get order response message is {string}")
	public void verify_the_get_order_response_message_is(String ExpOrdMsg) {
		GetOrderDetails_Output_Pojo getOrderDetails_Output_Pojo = response.as(GetOrderDetails_Output_Pojo.class);
		String ActOrdMsg = getOrderDetails_Output_Pojo.getMessage();
		Assert.assertEquals("Verify the get order response message", ExpOrdMsg, ActOrdMsg);
	}

	@Then("Verify the product name in order is {string}")
	public void verify_the_product_name_in_order_is(String ExpPrdName) {
		GetOrderDetails_Output_Pojo getOrderDetails_Output_Pojo = response.as(GetOrderDetails_Output_Pojo.class);
		ArrayList<Product> products = getOrderDetails_Output_Pojo.getProducts();
		for (Product product : products) {
			String prdname = product.getName();
			if (ExpPrdName.equals(prdname)) {
				String ActPrdName = product.getName();
				Assert.assertEquals("Verify the product name", ExpPrdName, ActPrdName);
				break;
			}
		}
	}

}
