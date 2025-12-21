package com.manojdev.address.address.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.manojdev.address.address.entity.Address;
import com.manojdev.address.address.repository.AddressRepository;

@Service
public class AddressServiceImpl implements AddressService {

	private final AddressRepository addressRepository;
	
	
	@Autowired
  public  AddressServiceImpl(AddressRepository addressRepository) {
		this.addressRepository=addressRepository;
	
	} 

	@Override
	public Address saveaddress(Address address) {
		return addressRepository.save(address) ;
	}

	@Override
	public Address updateAddress(Long id, Address address) {

	    Address updateAddress = addressRepository.findById(id)
	            .orElseThrow(() -> new RuntimeException("Address not found with id: " + id));

	    updateAddress.setCity(address.getCity());
	    updateAddress.setCountry(address.getCountry());
	    updateAddress.setHouseno(address.getHouseno());
	    updateAddress.setPincode(address.getPincode());
	    updateAddress.setStreet(address.getStreet());

	    return addressRepository.save(updateAddress);
	}


	

	@Override
	public Address deleteAddress(Long id) {

        Address address = addressRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Address not found with id: " + id));

        addressRepository.delete(address);

        return address;


        
	}

	@Override
	public Address getaddressById(Long id) {
		
		
		return addressRepository.findById(id).orElseThrow();
	}

	
	@Override
	public List<Address> savedAddressList(List<Address> addresses) {
	    return addressRepository.saveAll(addresses);
	}

	
	
	//custom methods
	public List<Address> findByCityName(String city){
		
		return addressRepository.findByCityName(city);
	}
	
	

	//I want to print city=hyderabad,pincode=50082
	public List<Address>findByCityWithPincode(String city,String pincode){
		
	return addressRepository.findByCityWithPincode(city, pincode);	
	}
 @Override
	 public Long cityCount(String city) {
	        return addressRepository.countByCity(city);
	    }
	

}

