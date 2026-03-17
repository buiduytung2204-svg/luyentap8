/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.luyentap8;

import java.util.concurrent.CompletableFuture;

public class AsyncBankingSystem {

    private static String authenticate(String customerId) {
        System.out.println("[1] Dang xac thuc thong tin tai khoan: " + customerId + "...");
        sleep(1000);
        if (customerId == null || customerId.trim().isEmpty() || customerId.equals("HACKER")) {
            throw new RuntimeException("Xac thuc that bai! Thong tin khong hop le.");
        }
        System.out.println("[1] Xac thuc thanh cong.");
        return customerId;
    }

    private static double checkBalance(String customerId, double requestedAmount) {
        System.out.println("[2] Dang kiem tra so du cho tai khoan " + customerId + "...");
        sleep(1500);
        double currentBalance = 5000.0;

        if (currentBalance < requestedAmount) {
            throw new RuntimeException("So du khong đu! (Yeu cau: " + requestedAmount + ", Hien co: " + currentBalance + ")");
        }
        System.out.println("[2] So du du de thuc hien giao dich.");
        return requestedAmount;
    }

    private static String transferMoney(double amount) {
        System.out.println("[3] Dang thuc hien chuyen khoan so tien: $" + amount + "...");
        sleep(2000);
        return "GIAO DICH THANH CONG: Da chuyen $" + amount;
    }

    private static void sleep(int millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public static void runTransaction(String customerId, double amount) {
        System.out.println("\n--- BAT ĐAU GIAO DICH CHO: " + customerId + " ---");
        
        CompletableFuture<Void> future = CompletableFuture.supplyAsync(() -> authenticate(customerId))
                .thenApplyAsync(id -> checkBalance(id, amount))
                .thenApplyAsync(validAmount -> transferMoney(validAmount))
                .exceptionally(ex -> {
                    System.err.println("Giao dich bi huy bo. Loi: " + ex.getCause().getMessage());
                    return "GIAO DICH THAT BAI";
                })
                .thenAccept(result -> System.out.println("Ket qua cuoi cung: " + result));

        future.join(); 
    }

    public static void main(String[] args) {
        runTransaction("USER_01", 1500.0);
        runTransaction("USER_02", 9000.0);
        runTransaction("HACKER", 500.0);
    }
}
