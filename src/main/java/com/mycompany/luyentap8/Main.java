/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.luyentap8;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("\n====== MENU TONG ======");
            System.out.println("1. Chay Bai 1 (Quan ly sinh vien)");
            System.out.println("2. Chay Bai 2 (Payment Factory)");
            System.out.println("3. Chay Bai 3 (Async Banking)");
            System.out.println("0. Thoat chuong trinh");
            System.out.print("Chon bai muon test (0-3): ");
            
            int choice = scanner.nextInt();
            System.out.println(); // Xuống dòng cho đẹp

            switch (choice) {
                case 1:
                    // Gọi hàm main của Bài 1
                    StudentManager.main(new String[]{}); 
                    break;
                case 2:
                    // Gọi hàm main của Bài 2
                    PaymentSystemDemo.main(new String[]{});
                    break;
                case 3:
                    // Gọi hàm main của Bài 3
                    AsyncBankingSystem.main(new String[]{});
                    break;
                case 0:
                    System.out.println("Da thoat chuong trinh.");
                    scanner.close();
                    return;
                default:
                    System.out.println("Lua chon khong hop le");
            }
        }
    }
}
