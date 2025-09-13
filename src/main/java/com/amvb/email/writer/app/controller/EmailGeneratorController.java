package com.amvb.email.writer.app.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.amvb.email.writer.app.request.EmailRequest;
import com.amvb.email.writer.app.service.EmailGeneratorService;

@RestController
@RequestMapping("/api/email")
public class EmailGeneratorController {

	@Autowired
	EmailGeneratorService service;
	@PostMapping("/generate")
	public ResponseEntity<String> generateEmail(@RequestBody EmailRequest emailRequest){
		
		String response=service.generateEmailReply(emailRequest);
		
		return ResponseEntity.ok(response);
		
	}
}
