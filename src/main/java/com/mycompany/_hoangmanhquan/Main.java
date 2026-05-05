/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany._hoangmanhquan;

import java.util.Scanner;
/**
 *
 * @author PV
 */
public class Main {
    //Khoi tao menu
    static Menu menu = new Menu("==========  MENU  ==========");
    //Khoi tao danh sach bac si
    static DanhSachBacSi dsBacSi = new DanhSachBacSi();
    
    private static void taoMenu(){
        // Tao Menu va them cac chuc nang
        menu.themMuc("Thoat chuong trinh.");
        menu.themMuc("Doc file va hien thi danh sach");
        menu.themMuc("Hien thi danh sach");
        menu.themMuc("Sap xep tang dan theo ten");
        menu.themMuc("Sap xep theo nam kinh nghiem va ten");
        menu.themMuc("Sap xep theo ten chuyen khoa, nam kinh nghiem va ten");
        menu.themMuc("Them bac si moi");
        menu.themMuc("Sua thong tin bac si");
        menu.themMuc("Xoa bac si");
        menu.themMuc("Tim kiem theo ma");
        menu.themMuc("Tim kiem theo ten");
        menu.themMuc("Xuat danh sach ra file");
    }
        
    public static void main(String[] args){
        taoMenu();
        int luaChon;
        Scanner sc = new Scanner(System.in);
               
        while (true) {            
            // hien Menu va lay lua chon
            luaChon = menu.layLuaChon();

            switch (luaChon) {               
                case 0 -> {
                    Menu.noiTamBiet();
                    sc.close();
                    return;
                }
                case 1 -> {
                    System.out.println(menu.getList().get(1));
                    dsBacSi.docFileVaHienThi(sc);
                    System.out.print("Nhan Enter de tiep tuc...");
                    sc.nextLine();
                }
                case 2 -> {
                    System.out.println(menu.getList().get(2));
                    dsBacSi.xuat();
                    System.out.print("Nhan Enter de tiep tuc...");
                    sc.nextLine();
                }
                case 3 -> {
                    System.out.println(menu.getList().get(3));
                    dsBacSi.sapXepTangDanTheoTenVaHienThi();
                    System.out.print("Nhan Enter de tiep tuc...");
                    sc.nextLine();
                }
                case 4 -> {
                    System.out.println(menu.getList().get(4));
                    dsBacSi.sapXepTheoNamKinhNghiemVaTenVaHienThi();
                    System.out.print("Nhan Enter de tiep tuc...");
                    sc.nextLine();
                }
                case 5 -> {
                    System.out.println(menu.getList().get(5));
                    dsBacSi.sapXepTheoChuyenKhoaNamKNVaTenVaHienThi();
                    System.out.print("Nhan Enter de tiep tuc...");
                    sc.nextLine();
                }
                case 6 -> {
                    System.out.println(menu.getList().get(6));
                    dsBacSi.themBacSiMoi(sc);
                    System.out.print("Nhan Enter de tiep tuc...");
                    sc.nextLine();
                }
                case 7 -> {
                    System.out.println(menu.getList().get(7));
                    dsBacSi.suaBacSi(sc);
                    System.out.print("Nhan Enter de tiep tuc...");
                    sc.nextLine();
                }
                case 8 -> {
                    System.out.println(menu.getList().get(8));
                    dsBacSi.xoaBacSiTuBanPhim(sc);
                    System.out.print("Nhan Enter de tiep tuc...");
                    sc.nextLine();
                }
                case 9 -> {
                    System.out.println(menu.getList().get(9));
                    dsBacSi.timKiemTheoMa(sc);
                    System.out.print("Nhan Enter de tiep tuc...");
                    sc.nextLine();
                }
                case 10 -> {
                    System.out.println(menu.getList().get(10));
                    dsBacSi.timKiemTheoTen(sc);
                    System.out.print("Nhan Enter de tiep tuc...");
                    sc.nextLine();
                }
                case 11 -> {
                    System.out.println(menu.getList().get(11));
                    dsBacSi.xuatDanhSach(sc);
                    System.out.print("Nhan Enter de tiep tuc...");
                    sc.nextLine();
                }
                default -> {
                    System.out.println("============================");
                    System.out.println("Chuc nang chua duoc phat trien...!");
                }
            }
        }
    }
}
