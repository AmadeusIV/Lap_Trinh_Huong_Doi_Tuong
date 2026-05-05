/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany._hoangmanhquan;

/**
 *
 * @author PV
 */
public class BacSi {
    // Bien
    private String maBS;
    private String tenBS;
    private int namKinhNghiem;
    private String chuyenKhoa;
    private boolean laTruongKhoa;
    private char gioiTinh;
    private String soDienThoai;
    private double luongCoBan;
    
    //Contructor
    public BacSi(String maBS, String tenBS, int namKinhNghiem, String chuyenKhoa, boolean laTruongKhoa, char gioiTinh, String soDienThoai, double luongCoBan) {
        this.maBS = maBS;
        this.tenBS = tenBS;
        this.namKinhNghiem = namKinhNghiem;
        this.chuyenKhoa = chuyenKhoa;
        this.laTruongKhoa = laTruongKhoa;
        this.gioiTinh = gioiTinh;
        this.soDienThoai = soDienThoai;
        this.luongCoBan = luongCoBan;
    }

    //get set
    public String getMaBS() {
        return maBS;
    } public void setMaBS(String maBS) {
        this.maBS = maBS;
    }
    public String getTenBS() {
        return tenBS;
    } public void setTenBS(String tenBS) {
        this.tenBS = tenBS;
    }
    public int getNamKinhNghiem() {
        return namKinhNghiem;
    } public void setNamKinhNghiem(int namKinhNghiem) {
        this.namKinhNghiem = namKinhNghiem;
    }
    public String getChuyenKhoa() {
        return chuyenKhoa;
    } public void setChuyenKhoa(String chuyenKhoa) {
        this.chuyenKhoa = chuyenKhoa;
    }
    public boolean isLaTruongKhoa() {
        return laTruongKhoa;
    } public void setLaTruongKhoa(boolean laTruongKhoa) {
        this.laTruongKhoa = laTruongKhoa;
    }
    public char getGioiTinh() {
        return gioiTinh;
    } public void setGioiTinh(char gioiTinh) {
        this.gioiTinh = gioiTinh;
    }
    public String getSoDienThoai() {
        return soDienThoai;
    } public void setSoDienThoai(String soDienThoai) {
        this.soDienThoai = soDienThoai;
    }
    public double getLuongCoBan() {
        return luongCoBan;
    }
    public void setLuongCoBan(double luongCoBan) {
        this.luongCoBan = luongCoBan;
    }
    
    
    @Override
    public String toString(){
        String chucVu = laTruongKhoa ? "Truong khoa" : "Bac si";
        char gioiTinhUpper = Character.toUpperCase(gioiTinh);
        String gioiTinhHienThi = switch (gioiTinhUpper) {
            case 'M' -> "Nam";
            case 'F' -> "Nu";
            default -> "Khac";
        };
        return String.format("|%-6s|%-20s|%4d|%-22s|%-12s|%-5s|%12s|%12.0f|", maBS, tenBS, namKinhNghiem, chuyenKhoa, chucVu, gioiTinhHienThi, soDienThoai, luongCoBan);
    }
}
