package com.ajio.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ajio.entity.OTPEntity;

@Repository
public interface OTPRepository extends JpaRepository<OTPEntity, Integer>
{
	public OTPEntity findByMobileAndOtp(String mobile,long otp);
}
