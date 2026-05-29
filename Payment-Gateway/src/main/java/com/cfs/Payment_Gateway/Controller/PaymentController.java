package com.cfs.Payment_Gateway.Controller;

import com.cfs.Payment_Gateway.Entity.PaymentOrder;
import com.cfs.Payment_Gateway.Service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin
@RequestMapping("/api/payment")
public class PaymentController {
    @Autowired
    private PaymentService paymentService;
    @PostMapping("/create-order")
    public ResponseEntity<String>createorder(@RequestBody PaymentOrder order)
    {
        try
        {
            String response=paymentService.createorder(order);
            return ResponseEntity.ok(response);
        }
        catch (Exception e)
        {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error Creating the Order");

        }
    }
    @PostMapping("/update-order")
    public ResponseEntity<String>updateOrderStatus(@RequestParam String paymentid,@RequestParam String orderid,@RequestParam String status)
    {
        paymentService.updateOrderStatus(paymentid,orderid,status);
        System.out.println("Order Placed SuccessFully..");
        return ResponseEntity.ok("Order Update SuccessFully..");
    }
}
