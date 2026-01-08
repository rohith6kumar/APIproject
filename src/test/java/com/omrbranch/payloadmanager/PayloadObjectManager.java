package com.omrbranch.payloadmanager;

import com.omrbranch.payload.address.AddressPayload;
import com.omrbranch.payload.createorder.CreateOrderPayload;
import com.omrbranch.payload.favourites.FavouritesPayload;

public class PayloadObjectManager {
	private static PayloadObjectManager payloadObjectManager;
	private AddressPayload addressPayload;
	private FavouritesPayload favouritesPayload;
	private CreateOrderPayload createOrderPayload;

	private PayloadObjectManager() {
	}

	public synchronized static PayloadObjectManager getPayloadInstance() {
		if (payloadObjectManager == null) {
			payloadObjectManager = new PayloadObjectManager();

		}
		return payloadObjectManager;

	}

	public AddressPayload getAddressPayload() {
		return (addressPayload == null) ? addressPayload = new AddressPayload() : addressPayload;
	}

	public FavouritesPayload getFavouritesPayload() {
		return (favouritesPayload == null) ? favouritesPayload = new FavouritesPayload() : favouritesPayload;
	}

	public CreateOrderPayload getCreateOrderPayload() {
		return (createOrderPayload == null) ? createOrderPayload = new CreateOrderPayload() : createOrderPayload;
	}

}
