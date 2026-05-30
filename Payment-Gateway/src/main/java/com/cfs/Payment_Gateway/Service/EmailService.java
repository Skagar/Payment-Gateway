package com.cfs.Payment_Gateway.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {
    @Autowired
    private JavaMailSender javaMailSender;
    public void sendEmail(String toEmail,String name,String Course,double amount)
    {
        SimpleMailMessage mailMessage=new SimpleMailMessage();
        mailMessage.setTo(toEmail);
        mailMessage.setSubject("Payment Successful "+ Course);
        mailMessage.setText("Hi "+name+", \n \n"+
                "Thank you for enrolling in "+Course+"\n"+
                "We are looking forward to see you in live class\n\n");
        javaMailSender.send(mailMessage);
    }
}
