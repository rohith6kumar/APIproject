package com.omrbranch.payload.address;

import com.omrbranch.pojo.adduseraddress.AddUserAddress_Input_Pojo;
import com.omrbranch.pojo.citylist.CityList_Input_Pojo;
import com.omrbranch.pojo.deleteuseraddress.DeleteUserAddress_Input_Pojo;
import com.omrbranch.pojo.setaddress.SetAddress_Input_Pojo;
import com.omrbranch.pojo.updateuseraddress.UpdateUserAddress_Input_Pojo;

public class AddressPayload {

	public CityList_Input_Pojo addCityListPayload(String stateId) {
		CityList_Input_Pojo cityList_Input_Pojo = new CityList_Input_Pojo(stateId);
		return cityList_Input_Pojo;

	}

	public AddUserAddress_Input_Pojo addUserAddressPayload(String firstName, String lastName, String mobileNo,
			String aprtName, int stateId, int cityId, int countryId, String zipCode, String address,
			String addressType) {
		AddUserAddress_Input_Pojo addUserAddress_Input_Pojo = new AddUserAddress_Input_Pojo(firstName, lastName,
				mobileNo, aprtName, stateId, cityId, countryId, zipCode, address, addressType);
		return addUserAddress_Input_Pojo;

	}

	public UpdateUserAddress_Input_Pojo updateUserAddressPayload(String addressId, String firstName, String lastName,
			String mobileNo, String aprtName, int stateId, int cityId, int countryId, String zipCode, String address,
			String addressType) {
		UpdateUserAddress_Input_Pojo updateUserAddress_Input_Pojo = new UpdateUserAddress_Input_Pojo(addressId,
				firstName, lastName, mobileNo, aprtName, stateId, cityId, countryId, zipCode, address, addressType);
		return updateUserAddress_Input_Pojo;

	}
	
	public SetAddress_Input_Pojo setUserAddressPayload(String addressIdText, String cartIdText) {
		SetAddress_Input_Pojo setAddress_Input_Pojo = new SetAddress_Input_Pojo(addressIdText, cartIdText);
		return setAddress_Input_Pojo;
	}

	public DeleteUserAddress_Input_Pojo deleteAddressPayload(String addressId) {
		DeleteUserAddress_Input_Pojo deleteUserAddress_Input_Pojo = new DeleteUserAddress_Input_Pojo(addressId);
		return deleteUserAddress_Input_Pojo;

	}

}
