package com.example.demo.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.models.registration;

import com.example.demo.repository.registrationrepository;

@Service
public class registrationservices {
 @Autowired
 registrationrepository repo;

 
 	
 	public String adduser(registration r) {
 		repo.save(r);
 		return "successfully added";
 	}
}	

