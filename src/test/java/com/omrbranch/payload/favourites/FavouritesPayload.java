package com.omrbranch.payload.favourites;

import com.omrbranch.pojo.adduserfavourites.ManageUserFavourites_Input_Pojo;
import com.omrbranch.pojo.productlist.ProductList_Input_Pojo;
import com.omrbranch.pojo.removeuserfavourites.RemoveUserFavourites_Input_Pojo;

public class FavouritesPayload {

	public ProductList_Input_Pojo productListPayload(String categoryIdText, String pgNoTxt) {
		ProductList_Input_Pojo productList_Input_Pojo = new ProductList_Input_Pojo(categoryIdText, pgNoTxt);
		return productList_Input_Pojo;
	}

	public ManageUserFavourites_Input_Pojo manageUserFavouritesPayload(String productIdText, String variationIdText) {
		ManageUserFavourites_Input_Pojo manageUserFavourites_Input_Pojo = new ManageUserFavourites_Input_Pojo(
				productIdText, variationIdText);
		return manageUserFavourites_Input_Pojo;
	}
	
	public RemoveUserFavourites_Input_Pojo removeUserFavourites(String productIdText, String variationIdText) {
		RemoveUserFavourites_Input_Pojo removeUserFavourites_Input_Pojo = new RemoveUserFavourites_Input_Pojo(productIdText, variationIdText);
		return removeUserFavourites_Input_Pojo;
	}
}
