package com.ajio.request;

public class VerifyOtpRequest 
{
	private String mobile;
	
	private long otp;

	public String getMobile()
	{
		return mobile;
	}

	public void setMobile(String mobile)
	{
		this.mobile = mobile;
	}

	public long getOtp() 
	{
		return otp;
	}

	public void setOtp(long otp)
	{
		this.otp = otp;
	}
	
	
}
