package com.omrbranch.fepojo;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.omrbranch.baseclass.BaseClass;


public class OrderConfirmationPage extends BaseClass{
	
	public OrderConfirmationPage() {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//button[@id='placeOrder']")
	private WebElement btnPlaceOrder;
	
	@FindBy(id="email")
	private WebElement txtEmailId;
	
	@FindBy(id="pass")
	private WebElement txtPassword;
	
	@FindBy(xpath="//button[text()='Login']")
	private List<WebElement> lstBtnLogin;
	
	@FindBy(xpath="//a[contains(text(),'Welcome Rohith')]")
	private WebElement txtRohith;
	
	@FindBy(xpath="//a[text()='My Account']")
	private WebElement btnMyAccount;
	
	@FindBy(xpath="//a[@id='v-pills-orders-tab']")
	private WebElement btnOrders;
	
	@FindBy(xpath="(//a[text()='More Details'])[1]")
	private WebElement btnMoreDetails;
	
	@FindBy(xpath="(//span[@class='font16 fontNormal color36'])[1]")
	private WebElement txtOrderNo;
	
	//assertion
	@FindBy(xpath="//h5[text()='Order Details']")
	private WebElement txtOrderDetails;

	public WebElement getBtnPlaceOrder() {
		return btnPlaceOrder;
	}

	public WebElement getTxtEmailId() {
		return txtEmailId;
	}

	public WebElement getTxtPassword() {
		return txtPassword;
	}

	public List<WebElement> getLstBtnLogin() {
		return lstBtnLogin;
	}

	public WebElement getTxtRohith() {
		return txtRohith;
	}

	public WebElement getBtnMyAccount() {
		return btnMyAccount;
	}

	public WebElement getBtnOrders() {
		return btnOrders;
	}

	public WebElement getBtnMoreDetails() {
		return btnMoreDetails;
	}

	public WebElement getTxtOrderNo() {
		return txtOrderNo;
	}
	
	public WebElement getTxtOrderDetails() {
		return txtOrderDetails;
	}

	public void loginAgain(String emailId, String password) throws IOException {
		elementSendKeys(txtEmailId, emailId);
		elementSendKeys(txtPassword, password);
		elementClick(lstBtnLogin.get(0));
		elementClick(txtRohith);
		elementClick(btnMyAccount);
		elementClick(btnOrders);
		elementClick(btnMoreDetails);
	}
	public String getOrderNo() throws IOException {
		String orderNo = elementGetText(txtOrderNo);
		return orderNo;
	}
	
	public String getOrderDetailsText() {
		String orderDetailsText = elementGetText(txtOrderDetails);
		return orderDetailsText;
	}
	
	


}
