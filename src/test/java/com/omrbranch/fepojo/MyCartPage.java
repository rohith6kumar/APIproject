package com.omrbranch.fepojo;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.omrbranch.baseclass.BaseClass;

public class MyCartPage extends BaseClass {

	public MyCartPage() {
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//div[contains(@class,'diffAddres addAddress')]")
	private WebElement lnkAddress;

	@FindBy(id = "address_type")
	private WebElement ddnAddressType;

	@FindBy(xpath = "(//input[@name='first_name'])[1]")
	private WebElement txtFirstName;

	@FindBy(xpath = "(//input[@name='last_name'])[1]")
	private WebElement txtLastName;

	@FindBy(xpath = "(//input[@name='mobile'])[1]")
	private WebElement txtContactNo;

	@FindBy(xpath = "//input[@name='apartment']")
	private WebElement txtHouseNo;

	@FindBy(xpath = "//input[@name='address']")
	private WebElement txtAddress;

	@FindBy(xpath = "//select[@name='state']")
	private WebElement ddnState;

	@FindBy(xpath = "//select[@name='city']")
	private WebElement ddnCity;

	@FindBy(xpath = "//input[@name='zipcode']")
	private WebElement txtPinCode;

	@FindBy(xpath = "(//button[text()='Save'])[3]")
	private WebElement btnSave;

	// assertion
	@FindBy(xpath = "//div[text()='Delivery Address']")
	private WebElement txtdeliveryAddress;

	@FindBy(id = "payment_type")
	private WebElement ddnPaymentType;

	@FindBy(xpath = "//label[text()=' Visa ']")
	private WebElement chkCardType;

	@FindBy(xpath = "//input[@name='card_no']")
	private WebElement txtCardNo;

	@FindBy(id = "month")
	private WebElement ddnMonth;

	@FindBy(id = "year")
	private WebElement ddnYear;

	@FindBy(xpath = "//input[@name='cvv']")
	private WebElement txtCVV;

	@FindBy(xpath = "//button[@id='placeOrder']")
	private WebElement btnPlaceOrder;

	public WebElement getLnkAddress() {
		return lnkAddress;
	}

	public WebElement getDdnAddressType() {
		return ddnAddressType;
	}

	public WebElement getTxtFirstName() {
		return txtFirstName;
	}

	public WebElement getTxtLastName() {
		return txtLastName;
	}

	public WebElement getTxtContactNo() {
		return txtContactNo;
	}

	public WebElement getTxtHouseNo() {
		return txtHouseNo;
	}

	public WebElement getTxtAddress() {
		return txtAddress;
	}

	public WebElement getDdnState() {
		return ddnState;
	}

	public WebElement getDdnCity() {
		return ddnCity;
	}

	public WebElement getTxtPinCode() {
		return txtPinCode;
	}

	public WebElement getBtnSave() {
		return btnSave;
	}

	public WebElement getTxtdeliveryAddress() {
		return txtdeliveryAddress;
	}

	public WebElement getDdnPaymentType() {
		return ddnPaymentType;
	}

	public WebElement getChkCardType() {
		return chkCardType;
	}

	public WebElement getTxtCardNo() {
		return txtCardNo;
	}

	public WebElement getDdnMonth() {
		return ddnMonth;
	}

	public WebElement getDdnYear() {
		return ddnYear;
	}

	public WebElement getTxtCVV() {
		return txtCVV;
	}

	public WebElement getBtnPlaceOrder() {
		return btnPlaceOrder;
	}

	public void addDeliveryAddress(String address_type, String first_name, String last_name, String mobile,
			String apartment, String address, String state, String city, String zipcode)
			throws InterruptedException {
		elementClickJs(lnkAddress);
		selectOptionByValue(ddnAddressType, address_type);
		elementSendKeysJs(txtFirstName, first_name);
		elementSendKeysJs(txtLastName, last_name);
		elementSendKeysJs(txtContactNo, mobile);
		elementSendKeysJs(txtHouseNo, apartment);
		elementSendKeysJs(txtAddress, address);
		Thread.sleep(1000);
		selectOptionByValue(ddnState, state);
		selectOptionByText(ddnCity, city);
		elementSendKeysJs(txtPinCode, zipcode);
		elementClick(btnSave);
		Thread.sleep(1000);
	}

	public String getdeliveryAddressText() {
		String deliveryAddressText = elementGetText(txtdeliveryAddress);
		return deliveryAddressText;
	}

	public void addPaymentOption(String cardType, String cardNo, String month, String year, String cvv)
			throws InterruptedException {
		Thread.sleep(2000);
		selectOptionByValue(ddnPaymentType, cardType);
		elementClickJs(chkCardType);
		elementSendKeysJs(txtCardNo, cardNo);
		selectOptionByValue(ddnMonth, month);
		selectOptionByValue(ddnYear, year);
		elementSendKeysJs(txtCVV, cvv);
		Thread.sleep(2000);
		elementClick(btnPlaceOrder);
	}

}
