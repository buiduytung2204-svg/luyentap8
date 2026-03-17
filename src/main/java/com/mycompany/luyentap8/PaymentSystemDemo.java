/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.luyentap8;

public class PaymentSystemDemo {
    public static void main(String[] args) {
        System.out.println("--- DEMO PAYMENT FACTORY ---");
        
        Payment payment1 = PaymentFactory.getPaymentMethod("CREDITCARD");
        payment1.processPayment(150.50);

        Payment payment2 = PaymentFactory.getPaymentMethod("PAYPAL");
        payment2.processPayment(89.99);

        Payment payment3 = PaymentFactory.getPaymentMethod("CASH");
        payment3.processPayment(20.00);
    }
}
    