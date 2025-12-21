package com.manojdev.address.address.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.manojdev.address.address.entity.Address;


@Repository
public interface AddressRepository extends JpaRepository<Address , Long> {

	@Query("select a from Address a where a.city=:city")
	public List<Address> findByCityName( @Param("city") String city);
	

//I want to print city=hyderabad,pincode=50082

@Query("select a from Address a where a.city=:city and a.pincode=:pincode")

public List<Address> findByCityWithPincode(@Param("city") String city,
		                                  @Param("pincode") String pincode);




//find  total count  of city= hyderabad



///@Query("select a from Address  a where a.city=:city")

public long countByCity(String city); 

}