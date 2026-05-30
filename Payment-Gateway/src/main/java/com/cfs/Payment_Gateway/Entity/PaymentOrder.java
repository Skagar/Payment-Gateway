package com.cfs.Payment_Gateway.Entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name="payment_order")
public class PaymentOrder {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String email;
    private String phone;
    private String courseName;
    private Double amount;
    private String orderid;
    private String paymentid;
    private String status;
    private LocalDateTime createdat;

    public PaymentOrder() {
    }

    public PaymentOrder(String name, String email, String phone, String courseName, Double amount, String orderid, String paymentid, String status, LocalDateTime createdat) {
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.courseName = courseName;
        this.amount = amount;
        this.orderid = orderid;
        this.paymentid = paymentid;
        this.status = status;
        this.createdat = createdat;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public String getOrderid() {
        return orderid;
    }

    public void setOrderid(String orderid) {
        this.orderid = orderid;
    }

    public String getPaymentid() {
        return paymentid;
    }

    public void setPaymentid(String paymentid) {
        this.paymentid = paymentid;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getCreatedat() {
        return createdat;
    }

    public void setCreatedat(LocalDateTime createdat) {
        this.createdat = createdat;
    }
}
