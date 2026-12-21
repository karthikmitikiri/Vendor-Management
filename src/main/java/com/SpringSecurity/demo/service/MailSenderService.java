package com.SpringSecurity.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import com.SpringSecurity.demo.entity.Users;

@Service
public class MailSenderService {
	@Autowired
	private JavaMailSender mSender;
	
	public void registerMail(Users user) {
		SimpleMailMessage mm = new SimpleMailMessage();
		mm.setTo(user.getEmail());
		mm.setSubject(user.getUserName()+" Successfully Registerd as "+user.getRole());
		if((user.getRole().toString()).equalsIgnoreCase("Vendor")) {
			mm.setText("Dear "+user.getUserName()+", \n\n"+
					"You have successfully registered as "+ user.getRole()+"\n\n"+
					"Thank you. \n\nYour Details:"+
					"\nVendor Name: "+ user.getUserName()+
					"\nVendor id: "+ user.getId());
		}
		
		if((user.getRole().toString()).equalsIgnoreCase("customer")) {
			mm.setText("Dear "+user.getUserName()+", \n\n"+
					"You have successfully registered as "+ user.getRole()+"\n\n"+
					"Thank you. \n\nYour Details:"+
					"\nCustomer Name: "+ user.getUserName()+
					"\nCustomer id: "+ user.getId());
		}
	}

}
