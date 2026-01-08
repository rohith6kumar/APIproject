package com.omrbranch.pojo.getorderdetails;

import java.util.ArrayList;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class GetOrderDetails_Output_Pojo {
	
	public int status;
	public String message;
	public String currency;
	public Datum data;
	public ArrayList<Calendar> calendar;
	public String current_date;
	public ArrayList<Product> products;

}
