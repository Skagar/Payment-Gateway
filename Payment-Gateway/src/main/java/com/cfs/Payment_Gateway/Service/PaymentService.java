package com.cfs.Payment_Gateway.Service;

import com.cfs.Payment_Gateway.Entity.PaymentOrder;
import com.cfs.Payment_Gateway.Repo.PaymentRepo;
import com.razorpay.Order;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;
import netscape.javascript.JSObject;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class PaymentService {
    @Value("${razorpay.key_id}")
    private String keyid;
    @Value("${razorpay.key_secret}")
    private String keysecret;
    @Autowired
    private PaymentRepo paymentRepo;
    @Autowired
    private EmailService emailService;
    public String createorder(PaymentOrder orderdetails) throws RazorpayException {
        RazorpayClient client=new RazorpayClient(keyid,keysecret);

        JSONObject orderrequest=new JSONObject();
     orderrequest.put("amount",(int)(orderdetails.getAmount()*100));
     orderrequest.put("currency","INR");
     orderrequest.put("receipt","txn_"+ UUID.randomUUID());

     Order razorpayorder=client.orders.create(orderrequest); //Dependency - Client needs Order and order needs JSON object

        System.out.println(razorpayorder.toString());
        orderdetails.setOrderid(razorpayorder.get("id"));
        orderdetails.setStatus("Created");
        orderdetails.setCreatedat(LocalDateTime.now());
        paymentRepo.save(orderdetails);
        return razorpayorder.toString();
    }

    public void updateOrderStatus(String paymentid, String orderid, String status) {
        PaymentOrder order=paymentRepo.findByOrderid(orderid);
        order.setPaymentid(paymentid);
        order.setStatus(status);
        paymentRepo.save(order);
        if("Success".equalsIgnoreCase(order.getStatus()))
        emailService.sendEmail(order.getEmail(),order.getName(),order.getCourseName(),order.getAmount());
    }
}
