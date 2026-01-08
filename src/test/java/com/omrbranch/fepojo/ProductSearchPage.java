package com.omrbranch.fepojo;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.omrbranch.baseclass.BaseClass;


public class ProductSearchPage extends BaseClass{
	
	public ProductSearchPage() {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id="search")
	private WebElement txtSearchBox;
	
	public WebElement getTxtSearchBox() {
		return txtSearchBox;
	}
	
	public void searchProducts(String nutsTxt) {
		elementSendKeysEnter(txtSearchBox, nutsTxt);
	}
}
