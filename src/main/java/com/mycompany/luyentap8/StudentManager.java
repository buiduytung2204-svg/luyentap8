/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.luyentap8;

import java.util.ArrayList;
import java.util.Scanner;

public class StudentManager {
    private static ArrayList<Student> studentList = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n--- QUAN LY SINH VIEN ---");
            System.out.println("1. Them sinh vien moi");
            System.out.println("2. Hien thi danh sach");
            System.out.println("3. Tim kiem sinh vien theo ten");
            System.out.println("4. Xoa sinh vien theo MSSV");
            System.out.println("5. Thoat");
            System.out.print("Chon chuc nang (1-5): ");
            
            int choice = scanner.nextInt();
            scanner.nextLine(); // Xử lý trôi dòng

            switch (choice) {
                case 1: addStudent(); break;
                case 2: displayStudents(); break;
                case 3: searchStudent(); break;
                case 4: deleteStudent(); break;
                case 5: 
                    System.out.println("Da thoat chuong trinh.");
                    return;
                default: System.out.println("Lua chon khong hop le!");
            }
        }
    }

    private static void addStudent() {
        System.out.print("Nhap MSSV: ");
        String mssv = scanner.nextLine();
        System.out.print("Nhap Ten: ");
        String name = scanner.nextLine();
        System.out.print("Nhap GPA: ");
        double gpa = scanner.nextDouble();
        
        studentList.add(new Student(mssv, name, gpa));
        System.out.println("Them sinh vien thanh cong!");
    }

    private static void displayStudents() {
        if (studentList.isEmpty()) {
            System.out.println("Danh sach trong!");
            return;
        }
        System.out.println("\n--- DANH SACH SINH VIEN ---");
        for (Student s : studentList) {
            System.out.println(s.toString());
        }
    }

    private static void searchStudent() {
        System.out.print("Nhap ten can tim: ");
        String name = scanner.nextLine();
        boolean found = false;
        for (Student s : studentList) {
            if (s.getName().toLowerCase().contains(name.toLowerCase())) {
                System.out.println(s.toString());
                found = true;
            }
        }
        if (!found) System.out.println("Khong tim thay sinh vien nao ten: " + name);
    }

    private static void deleteStudent() {
        System.out.print("Nhap MSSV can xoa: ");
        String mssv = scanner.nextLine();
        boolean removed = studentList.removeIf(s -> s.getMssv().equals(mssv));
        
        if (removed) System.out.println("Đa xoa sinh vien co MSSV: " + mssv);
        else System.out.println("Khong tim thay sinh viên voi MSSV nay.");
    }
}
