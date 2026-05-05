/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany._hoangmanhquan;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
/**
 *
 * @author PV
 */
public class Menu {
    private final String tieuDe;
    private final List<String> danhSach = new ArrayList<>();

    // Constructor 1 tham so
    public Menu(String tieuDe) {
        this.tieuDe = tieuDe;
    }

    public void themMuc(String phanTu) {
        danhSach.add(phanTu);
    }

    // Ket thuc
    public static void noiTamBiet() {
        System.out.println("Hen gap lai. (Nhan F6 de khoi dong lai chuong trinh)");
    }

    public int layLuaChon() {
        Scanner sc = new Scanner(System.in);
        while (true) {
            try {
                hienThi();
                System.out.println("----------------------------");
                System.out.print("Hay chon mot chuc nang: ");
                int rs = Integer.parseInt(sc.nextLine());
                if (rs < 0) {
                    System.out.println("Lua chon phai la so khong am. Thu lai!");
                    continue;
                }
                System.out.println("============================");
                return rs;
            } catch (NumberFormatException e) {
                System.out.println("Lua chon khong hop le.");
            }
        }
    }

    // display
    public void hienThi() {
        System.out.println(tieuDe);
        for (int i = 0; i < danhSach.size(); i++) {
            String s = danhSach.get(i);
            System.out.println((i) + ". " + s);
        }
    }
    
    // Getter cho danhSach
    public List<String> getList() {
        return danhSach;
    }
}
