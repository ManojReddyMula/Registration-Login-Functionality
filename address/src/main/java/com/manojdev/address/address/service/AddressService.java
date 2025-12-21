package com.manojdev.address.address.service;

import java.util.List;

import com.manojdev.address.address.entity.Address;

public interface AddressService {



	Address saveaddress(Address address);

	Address updateAddress(Long id, Address address);

	Address deleteAddress(Long id);

	Address getaddressById(Long id);

	
	List<Address> savedAddressList(List<Address> addresses);
	
List<Address> findByCityName(String city);

List<Address> findByCityWithPincode(String city, String pincode);

Long cityCount(String city);


}
