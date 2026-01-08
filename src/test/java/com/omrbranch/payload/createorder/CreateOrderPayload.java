package com.omrbranch.payload.createorder;

import com.omrbranch.pojo.addtocart.AddToCart_Input_Pojo;
import com.omrbranch.pojo.createorder.CreateOrder_Input_Pojo;

public class CreateOrderPayload {

	public AddToCart_Input_Pojo addToCart(String productIdText, String variationIdText, String plus) {
		AddToCart_Input_Pojo addToCart_Input_Pojo = new AddToCart_Input_Pojo(productIdText, variationIdText, plus);
		return addToCart_Input_Pojo;
	}

	public CreateOrder_Input_Pojo createOrder(String Selectcard, String CardNo,
			String CardName, String Month, String Year, String CVV) {
		CreateOrder_Input_Pojo createOrder_Input_Pojo = new CreateOrder_Input_Pojo(Selectcard, CardNo,
				CardName, Month, Year, CVV);
		return createOrder_Input_Pojo;
	}
}
