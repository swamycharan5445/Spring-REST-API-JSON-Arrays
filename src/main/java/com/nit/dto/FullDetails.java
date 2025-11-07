package com.nit.dto;

import java.util.List;

import lombok.Data;

@Data
public class FullDetails 
{
	private String storeName;
	private List<UserDTo> userDTos;

}
