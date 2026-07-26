package com.example.mailTransfer.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.mailTransfer.dto.Transfer;
import com.example.mailTransfer.service.MailServiceWork;

import io.swagger.v3.oas.annotations.parameters.RequestBody;


@RestController
@RequestMapping("/mail")
public class MailController {
		
	@Autowired
	private  MailServiceWork service;
	
	public String sendMail(@RequestBody Transfer t) {
		service.sendMail(t);
		return "successfully ";
	}
}
