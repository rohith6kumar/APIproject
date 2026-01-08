package com.omrbranch.fepojo;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.omrbranch.baseclass.BaseClass;

public class LoginPage extends BaseClass {

	public LoginPage () {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id="email")
	private WebElement txtEmailId;
	
	@FindBy(id="pass")
	private WebElement txtPassword;
	
	@FindBy(xpath="//button[text()='Login']")
	private List<WebElement> lstBtnLogin;
	
	
	@FindBy(xpath="//a[contains(text(),'Welcome Rohith')]")
	private WebElement welcomeRohithText;

	public WebElement getTxtEmailId() {
		return txtEmailId;
	}

	public WebElement getTxtPassword() {
		return txtPassword;
	}

	public List<WebElement> getLstBtnLogin() {
		return lstBtnLogin;
	}
	
	public WebElement getWelcomeRohithText() {
		return welcomeRohithText;
	}

	public void login(String emailId, String password) {
		elementSendKeys(txtEmailId, emailId);
		elementSendKeys(txtPassword, password);
		elementClick(lstBtnLogin.get(0));
	}
	
	public String getLoginMessage() {
		String loginMessage = elementGetText(welcomeRohithText);
		return loginMessage;
	}
	
}
