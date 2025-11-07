package com.nit.controller;

import java.util.List;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.nit.dto.FullDetails;
import com.nit.dto.UserDTo;

@RestController
public class UserController 
{
	@PostMapping("/listofcars")
	public String UserData(@RequestBody List<UserDTo> userdto)
	{
		userdto.forEach(System.err::println);
		return "Data Successfully Inserted";
	}
	@PostMapping("/Arrayofcars")
	public String carData(@RequestBody FullDetails fullDetails)
	{
		System.err.println(fullDetails.getStoreName());
		System.err.println(fullDetails.getUserDTos());
		return "Full Data Inserted";
	}

}
