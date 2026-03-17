/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.luyentap8;

public class PaymentFactory {
    public static Payment getPaymentMethod(String type) {
        if (type == null) return null;
        
        return switch (type.toUpperCase()) {
            case "CREDITCARD" -> new CreditCardPayment();
            case "PAYPAL" -> new PayPalPayment();
            case "CASH" -> new CashPayment();
            default -> throw new IllegalArgumentException("Loai thanh toan khong ho tro: " + type);
        };
    }
}
