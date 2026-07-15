package com.ajio.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ajio.request.OTPRequest;
import com.ajio.request.VerifyOtpRequest;
import com.ajio.service.OTPService;

@RestController
@RequestMapping("otp")
public class OTPController 
{
	@Autowired
	OTPService otpService;
	
	@PostMapping("generate")
	public String generateOtp(@RequestBody OTPRequest otpRequest)
	{
		String mobile=otpRequest.getMobile();
		String name=otpRequest.getName();
		
		long responseOtp=otpService.saveOtp(mobile, name);
		
		return "Your one time Otp is : "+responseOtp;
	}
	
	@PostMapping("verify")
	public String verifyOtp(@RequestBody VerifyOtpRequest request)
	{
		 boolean response=otpService.verifyOtp(request.getMobile(), request.getOtp());
		 
		 if(response)
		 {
			 return "Otp verified successfully";
		 }
		 
		 return "Invalid Otp";
	}
}
