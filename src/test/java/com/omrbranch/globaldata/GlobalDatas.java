package com.omrbranch.globaldata;

import lombok.Data;

@Data
public class GlobalDatas {
	
	private static GlobalDatas globalDatas;
	private int statusCode;
	private String logtoken;
	private int stateIdNum;
	private int cityIdNum;
	private String addressIdText;
	private String stateIdText;
	private String cityIdText;
	private String actStateName;
	private String actCityName;
	private int address_id;
	private String categoryIdText;
	private int categoryId;
	private String variationIdText;
	private String productIdText;
	private String productName;
	private String specText;
	private String product;
	private String specification;
	private String cartIdText;
	private String orderNoText;
	private int latestOrderId;

	
	
	private GlobalDatas() {
		
	}
	
	public static synchronized GlobalDatas getGlobalDatasInstance() {
		if (globalDatas == null) {
			globalDatas = new GlobalDatas();
		}
		return globalDatas;
	}
}
