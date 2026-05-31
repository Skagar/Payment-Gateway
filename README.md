# 💳 Payment Gateway & Email Notification System

A Spring Boot backend application that integrates Razorpay for payment processing and JavaMail for sending email notifications. The application manages payment orders, stores transaction details in MySQL, and exposes REST APIs for payment-related operations.

## 🚀 Features

* 💳 Razorpay payment gateway integration
* 📦 Payment order creation and management
* 🗄️ MySQL database integration
* 📧 Email notifications using JavaMail
* 🔄 REST API based backend services
* 🏗️ Layered architecture using Spring Boot

## 🛠️ Tech Stack

* Java
* Spring Boot
* Spring Data JPA
* MySQL
* Razorpay API
* JavaMail Sender
* Maven

## 📂 Project Structure

```text
src
├── main
│   ├── java
│   │   └── com.cfs.Payment_Gateway
│   │       ├── Controller
│   │       │   └── PaymentController.java
│   │       ├── Entity
│   │       │   └── PaymentOrder.java
│   │       ├── Repo
│   │       │   └── PaymentRepo.java
│   │       ├── Service
│   │       │   ├── EmailService.java
│   │       │   └── PaymentService.java
│   │       └── PaymentGatewayApplication.java
│   └── resources
│       ├── static
│       ├── templates
│       └── application.properties
│
├── test
│   └── java
│       └── com.cfs.Payment_Gateway
│           └── PaymentGatewayApplicationTests.java
│
├── pom.xml
└── README.md
```

## ⚙️ How It Works

1. A payment request is received through the API.
2. The backend creates an order using the Razorpay API.
3. Order details are stored in the MySQL database.
4. Email notifications are sent to the user.
5. Payment information can be managed and tracked through the backend services.

## 🔗 External Services

* Razorpay API
* Gmail SMTP Service

## ⭐ If you find this repository useful, consider giving it a star on GitHub!
