package com.omrbranch.fepojo;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.omrbranch.baseclass.BaseClass;


public class ProductListingPage extends BaseClass{
	
	public ProductListingPage() {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//h5[text()='Happilo 100% Natural Premium California Almonds | Premium Badam Giri']")
	private WebElement productText;
	
	@FindBy(xpath="//a[@class='hover1 font16 fontsemibold colorWhite bgTheme px-4 py-1 radius50 dyna_btn addBtn-18']")
	private WebElement btnAdd;
	
	@FindBy(id="cart-23")
	private WebElement btnAddtoCart;
	
	@FindBy(xpath="//a[text()=' Go To Cart ']")
	private WebElement btnGoToCart2;
	
	@FindBy(xpath="//h5[text()='My Cart']")
	private WebElement myCart;

	public WebElement getBtnAdd() {
		return btnAdd;
	}

	public WebElement getBtnAddtoCart() {
		return btnAddtoCart;
	}

	public WebElement getBtnGoToCart2() {
		return btnGoToCart2;
	}
	
	public WebElement getMyCart() {
		return myCart;
	}
	
	public WebElement getProductText() {
		return productText;
	}

	public void addProducts() {
		elementClick(btnAdd);
		elementClick(btnAddtoCart);
		elementClickJs(btnGoToCart2);
		
	}
	
	public String getProductTxt() {
		String prodTxt = elementGetText(productText);
		return prodTxt;
		
	}

}
