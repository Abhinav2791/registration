package com.example.demo.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.models.registration;
import com.example.demo.services.registrationservices;


@RestController
@RequestMapping("/api/v1")
public class registrationcontroller {

	@Autowired
	registrationservices service;
	
	@PostMapping("/add")
	public String adduser(@RequestBody registration r) {
		return service.adduser(r);
	}
}