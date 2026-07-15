package com.ajio.service;

import com.ajio.AjioOtpVerificationApplication;
import java.security.SecureRandom;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ajio.entity.OTPEntity;
import com.ajio.repository.OTPRepository;

@Service
public class OTPService 
{
	private final AjioOtpVerificationApplication ajioOtpVerificationApplication;
	@Autowired
	OTPRepository otpRepository;

	OTPService(AjioOtpVerificationApplication ajioOtpVerificationApplication) {
		this.ajioOtpVerificationApplication = ajioOtpVerificationApplication;
	}
	
	//Saving Otp in database
	public long saveOtp(String mobile,String name)
	{
		OTPEntity otpEntity=new OTPEntity();
		
		otpEntity.setMobile(mobile);
		otpEntity.setName(name);
		otpEntity.setOtp(generateOtp());
		otpEntity.setStatus("Verified");
		
		OTPEntity response=otpRepository.save(otpEntity);
		
		if(response.getId()>0)
		{
			System.out.println("OTP generated successfully"+response);
		}
		else
		{
			System.out.println("Unable to generate OTP");
		}
		
		return response.getOtp();	
	}
	
	//Generating random Otp
	public long generateOtp()
	{
		SecureRandom random = new SecureRandom();

        int otp = 100000 + random.nextInt(900000);

        System.out.println("Generated OTP: " + otp);
		return otp;
	}
	
	//Verifying Otp with mobile and Otp
	
	public boolean verifyOtp(String mobile,long otp)
	{
		OTPEntity entity=otpRepository.findByMobileAndOtp(mobile, otp);
		
		
	//	if(entity.getMobile().equals(mobile) && entity.getOtp() == otp)
		
		if(entity ==null)
		{
			return false;
		}
		
			System.out.println("Your database mobile "+entity.getMobile());
			System.out.println("Your respose mobile : "+mobile);
			
			System.out.println("Your database Otp : "+entity.getOtp());
			System.out.println("Your response Otp : "+otp);
			
			return true;
		
	}
	
	
	
}
