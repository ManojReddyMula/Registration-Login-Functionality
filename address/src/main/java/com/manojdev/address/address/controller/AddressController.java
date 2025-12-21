package com.manojdev.address.address.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.manojdev.address.address.entity.Address;
import com.manojdev.address.address.service.AddressService;


@RestController
@RequestMapping("/address/v1")
public class AddressController {
	private final AddressService addressService;

	@Autowired
public AddressController(AddressService addressService) {
		this.addressService=addressService;
	}
	
	@PostMapping("/savedaddres")
	public ResponseEntity<Address> saveaddress(@RequestBody Address address){
		
		Address savedaddress= addressService.saveaddress(address);
		
		return ResponseEntity.status(HttpStatus.CREATED).body(savedaddress);
	}
	
	
	@PutMapping("/updateaddress/{id}")
	public ResponseEntity<Address> updateAddress(@PathVariable Long id,
		                                         @RequestBody Address address){
		
		Address updateaddress=addressService.updateAddress(id , address);
		return ResponseEntity.ok(updateaddress);
	}
	
	
	@DeleteMapping("/deleteaddress/{id}")
	
	public ResponseEntity<String> deleteAddress(@PathVariable  Long id){
	Address	deleted=addressService.deleteAddress(id);
	
		return ResponseEntity.ok("deleted succesfully"); 
	}
	
	
	
	@GetMapping("addressbyid/{id}")
	public ResponseEntity<Address> getaddressById(@PathVariable Long id){
		
	Address add=	addressService.getaddressById(id);
		
		return ResponseEntity.ok(add);
	}
	
	
	@PostMapping("/savedofaddress")
	public ResponseEntity<List<Address>> savedAddress(
	        @RequestBody List<Address> addresses){

	    List<Address> savedList = addressService.savedAddressList(addresses);
	    return ResponseEntity.status(HttpStatus.CREATED).body(savedList);
	}

//custom method
	
	@GetMapping("/findbycityname/{city}")
	public ResponseEntity<List<Address>> findByCityName(@PathVariable String city){
		List<Address> add=addressService.findByCityName(city);
		return ResponseEntity.status(HttpStatus.ACCEPTED).body(add);
	}
	
	
	//(Custom query)I want to print city=hyderabad,pincode=50082
	@GetMapping("findnamewithpincode/{city}/{pincode}")
	public ResponseEntity<List<Address>> findByNameWithPincode( @PathVariable String city,
			                                           @PathVariable String pincode){
		
		List<Address> added=addressService.findByCityWithPincode(city, pincode);
	   return ResponseEntity.status(HttpStatus.ACCEPTED).body(added);
	
	}
	
	@GetMapping("/totalcitycount/{city}")
	public ResponseEntity<Long> getCityCount(@PathVariable String city) {
        long count = addressService.cityCount(city);
        return ResponseEntity.ok(count);
    }
	
}
