/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany._hoangmanhquan;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;
/**
 *
 * @author PV
 */
public class DanhSachBacSi extends ArrayList<BacSi>{
    private String tenFileHienTai = null; // Luu ten file dang doc
    
    public void docTuFile(String tenFile) {
    int soDong = 0;
    
    try (BufferedReader br = new BufferedReader(new FileReader(tenFile))) {
        String dong;
        
        while ((dong = br.readLine()) != null) {
            soDong++;
            
            // Kiem tra dong trang
            if (dong.trim().isEmpty()) {
                System.out.println("Dong " + soDong + ": Dong trang (Empty line).");
                continue; // Bo qua, khong xu ly doan duoi
            }
            
            try {
                String[] parts = dong.split(",", -1);
                
                // Kiem tra so luong truong
                if (parts.length < 8) {
                    System.out.println("Dong " + soDong + ": Thieu du lieu (chi co " + parts.length + " truong).");
                    continue;
                }
                
                if (parts.length > 8) {
                    System.out.println("Dong " + soDong + ": Thua du lieu (co " + parts.length + " truong).");
                    continue;
                }
                
                // Parse cac truong
                String maBS = parts[0].trim();
                String tenBS = parts[1].trim();
                
                // Kiem tra truong rong truoc khi parse
                if (parts[2].trim().isEmpty()) {
                    throw new NumberFormatException("Nam kinh nghiem rong");
                }
                int namKinhNghiem = Integer.parseInt(parts[2].trim());
                
                String chuyenKhoa = parts[3].trim();
                
                // Kiem tra boolean
                String laTruongKhoaStr = parts[4].trim().toLowerCase();
                if (laTruongKhoaStr.isEmpty()) {
                    throw new IllegalArgumentException("Boolean rong");
                }
                if (!laTruongKhoaStr.equals("true") && !laTruongKhoaStr.equals("false")) {
                    throw new IllegalArgumentException("Boolean sai format: " + parts[4]);
                }
                boolean laTruongKhoa = Boolean.parseBoolean(laTruongKhoaStr);
                
                // Kiem tra gioi tinh
                String gioiTinhStr = parts[5].trim();
                if (gioiTinhStr.isEmpty()) {
                    throw new StringIndexOutOfBoundsException("Gioi tinh rong");
                }
                char gioiTinh = gioiTinhStr.charAt(0);
                
                String soDienThoai = parts[6].trim();
                
                // Kiem tra luong
                if (parts[7].trim().isEmpty()) {
                    throw new NumberFormatException("Luong co ban rong");
                }
                double luongCoBan = Double.parseDouble(parts[7].trim());
                
                // Them vao danh sach
                this.add(new BacSi(maBS, tenBS, namKinhNghiem, chuyenKhoa, laTruongKhoa, gioiTinh, soDienThoai, luongCoBan));
                
            } catch (NumberFormatException e) {
                System.out.println("Dong " + soDong + ": Loi sai kieu so - " + e.getMessage());
            } catch (IllegalArgumentException e) {
                System.out.println("Dong " + soDong + ": Loi logic - " + e.getMessage());
            } catch (StringIndexOutOfBoundsException e) {
                System.out.println("Dong " + soDong + ": Loi truong rong - " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Dong " + soDong + ": Loi khac - " + e.getMessage());
            }
        }
        
        System.out.println("Da doc thanh cong " + this.size() + " bac si tu file.");
        
        } catch (IOException e) {
            System.out.println("Loi doc file: " + e.getMessage());
        }
    }
    
    public void xuat() {
        if (this.isEmpty()) {
            System.out.println("Danh sach rong! Vui long doc file truoc.");
            return;
        }
        
        String header = String.format("|%3s|%-6s|%-20s|%4s|%-22s|%-12s|%-5s|%12s|%12s|", "STT", "MA BS", "TEN BS", "KN", "CHUYEN KHOA", "CHUC VU", "GT", "SDT","Luong"); 
        String separator = "+---+------+--------------------+----+----------------------+------------+-----+------------+------------+";
        
        System.out.println(separator);
        System.out.println(header);
        System.out.println(separator);
        
        for (int i = 0; i < this.size(); i++){
            BacSi bacSi = this.get(i);
            String duLieu = bacSi.toString();
            System.out.printf("|%3d%s%n", i + 1, duLieu);
        }
        System.out.println(separator);
    }
    
    // Sap xep tang dan theo ten
    public void sapXepTangDanTheoTen() {
        if (this.isEmpty()) {
            System.out.println("Danh sach rong! Vui long doc file truoc.");
            return;
        }
        Comparator<BacSi> compTen = new Comparator<BacSi>() {
            @Override
            public int compare(BacSi o1, BacSi o2) {
                return o1.getTenBS().compareToIgnoreCase(o2.getTenBS());
            }
        };
        this.sort(compTen);
    }
    
    // Sap xep theo nam kinh nghiem va ten
    public void sapXepTheoNamKinhNghiemVaTen() {
        if (this.isEmpty()) {
            System.out.println("Danh sach rong! Vui long doc file truoc.");
            return;
        }
        Comparator<BacSi> compNamKNVaTen = new Comparator<BacSi>() {
            @Override
            public int compare(BacSi o1, BacSi o2) {
                // So sanh theo nam kinh nghiem (tang dan)
                int soSanhNamKN = Integer.compare(o1.getNamKinhNghiem(), o2.getNamKinhNghiem());
                if (soSanhNamKN != 0) {
                    return soSanhNamKN;
                }
                // Neu nam kinh nghiem giong nhau, sap xep theo ten (tang dan)
                return o1.getTenBS().compareToIgnoreCase(o2.getTenBS());
            }
        };
        this.sort(compNamKNVaTen);
    }
    
    // Sap xep theo ten chuyen khoa, nam kinh nghiem va ten
    public void sapXepTheoChuyenKhoaNamKNVaTen() {
        if (this.isEmpty()) {
            System.out.println("Danh sach rong! Vui long doc file truoc.");
            return;
        }
        Comparator<BacSi> compChuyenKhoaNamKNVaTen = new Comparator<BacSi>() {
            @Override
            public int compare(BacSi o1, BacSi o2) {
                // So sanh theo ten chuyen khoa (tang dan)
                int soSanhChuyenKhoa = o1.getChuyenKhoa().compareToIgnoreCase(o2.getChuyenKhoa());
                if (soSanhChuyenKhoa != 0) {
                    return soSanhChuyenKhoa;
                }
                // Neu chuyen khoa giong nhau, so sanh theo nam kinh nghiem (tang dan)
                int soSanhNamKN = Integer.compare(o1.getNamKinhNghiem(), o2.getNamKinhNghiem());
                if (soSanhNamKN != 0) {
                    return soSanhNamKN;
                }
                // Neu nam kinh nghiem giong nhau, sap xep theo ten (tang dan)
                return o1.getTenBS().compareToIgnoreCase(o2.getTenBS());
            }
        };
        this.sort(compChuyenKhoaNamKNVaTen);
    }
    
    
    public void themBacSiMoi(BacSi bs) {
        this.add(bs);
    }

    public void capNhatBacSi(String maBSCanTim, String tenMoi) {
        int pos = timBacSiTheoMa(maBSCanTim);
        
        if (pos >= 0) {
            BacSi bs = this.get(pos);
            bs.setTenBS(tenMoi);
        } else {
            System.out.println("Loi: Khong tim thay Bac Si voi ma " + maBSCanTim);
        }
    }

    // Phuong thuc xoa Bac Si
    public void xoaBacSi(String tenBSCanXoa) {
        if (this.isEmpty()) {
            System.out.println("Danh sach rong! Khong co du lieu de xoa.");
            return;
        }
        // 1. Tim vi tri cua Bac Si theo Ten
        int pos = timBacSiTheoTen(tenBSCanXoa); 
        
        if (pos >= 0) {
        // 2. Xoa Bac Si tai vi tri tim duoc
            this.remove(pos);
            System.out.println("Da xoa Bac Si " + tenBSCanXoa + " thanh cong.");
        } else {
            System.out.println("Loi: Khong tim thay Bac Si voi ten " + tenBSCanXoa);
        }
    }
    
    // Phuong thuc tim kiem theo Ten
    public int timBacSiTheoTen(String ten) {
        for (int i = 0; i < this.size(); i++) {
            // Lay doi tuong BacSi tai vi tri i va so sanh Ten
            if (this.get(i).getTenBS().equalsIgnoreCase(ten)) {
                return i;
            }
        }
        return -1;
    }

    // Phuong thuc tim kiem theo Ma
    public int timBacSiTheoMa(String maBS) {
        for (int i = 0; i < this.size(); i++) {
            if (this.get(i).getMaBS().equalsIgnoreCase(maBS)) {
                return i;
            }
        }
        return -1;
    }
    
    // Tim kiem va hien thi theo ma
    public void timKiemVaHienThiTheoMa(String maBS) {
        if (this.isEmpty()) {
            System.out.println("Danh sach rong! Vui long doc file truoc.");
            return;
        }
        int pos = timBacSiTheoMa(maBS);
        if (pos >= 0) {
            BacSi bs = this.get(pos);
            // Tao danh sach tam chua ket qua tim kiem
            DanhSachBacSi ketQua = new DanhSachBacSi();
            ketQua.add(bs);
            ketQua.xuat();
        } else {
            System.out.println("Khong tim thay bac si voi ma: " + maBS);
        }
    }
    
    // Tim kiem va hien thi theo ten
    public void timKiemVaHienThiTheoTen(String ten) {
        if (this.isEmpty()) {
            System.out.println("Danh sach rong! Vui long doc file truoc.");
            return;
        }
        int pos = timBacSiTheoTen(ten);
        if (pos >= 0) {
            BacSi bs = this.get(pos);
            DanhSachBacSi ketQua = new DanhSachBacSi();
            ketQua.add(bs);
            ketQua.xuat();
        } else {
            System.out.println("Khong tim thay bac si voi ten: " + ten);
        }
    }
    
    // Doc file va hien thi (co the nhap ten file hoac dung file mac dinh)
    public void docFileVaHienThi(Scanner sc) {
        System.out.print("Nhap ten file de doc (Enter de dung file mac dinh 'DanhSachBacSi.txt'): ");
        String tenFile = sc.nextLine().trim();
        
        if (tenFile.isEmpty()) {
            tenFile = "DanhSachBacSi.txt";
        }
        
        // Kiem tra file co ton tai khong
        File file = new File(tenFile);
        if (!file.exists()) {
            System.out.println("Loi: File '" + tenFile + "' khong ton tai!");
            return;
        }
        
        this.clear();
        this.docTuFile(tenFile);
        this.tenFileHienTai = tenFile; // Luu ten file hien tai
        
        System.out.println("============================");
        System.out.println("Danh sach bac si:");
        System.out.println("============================");
        this.xuat();
        
        System.out.println("Da doc " + this.size() + " bac si tu file: " + tenFile);
    }
    
    // Helper method: Sap xep va hien thi ket qua
    private void sapXepVaHienThi(Runnable phuongThucSapXep) {
        if (this.isEmpty()) {
            System.out.println("Danh sach rong! Vui long doc file truoc.");
            return;
        }
        phuongThucSapXep.run();
        System.out.println("Da sap xep thanh cong!");
        System.out.println("============================");
        System.out.println("Danh sach sau khi sap xep:");
        System.out.println("============================");
        this.xuat();
    }
    
    // Sap xep tang dan theo ten va hien thi
    public void sapXepTangDanTheoTenVaHienThi() {
        sapXepVaHienThi(() -> this.sapXepTangDanTheoTen());
    }
    
    // Sap xep theo nam kinh nghiem va ten va hien thi
    public void sapXepTheoNamKinhNghiemVaTenVaHienThi() {
        sapXepVaHienThi(() -> this.sapXepTheoNamKinhNghiemVaTen());
    }
    
    // Sap xep theo ten chuyen khoa, nam kinh nghiem va ten va hien thi
    public void sapXepTheoChuyenKhoaNamKNVaTenVaHienThi() {
        sapXepVaHienThi(() -> this.sapXepTheoChuyenKhoaNamKNVaTen());
    }
    
    // Them bac si moi (nhap tu ban phim)
    public void themBacSiMoi(Scanner sc) {
        try {
            System.out.print("Nhap ma bac si: ");
            String maBS = sc.nextLine().trim();
            
            if (this.timBacSiTheoMa(maBS) >= 0) {
                System.out.println("Loi: Ma bac si da ton tai!");
                return;
            }
            
            System.out.print("Nhap ten bac si: ");
            String tenBS = sc.nextLine().trim();
            
            System.out.print("Nhap nam kinh nghiem: ");
            int namKinhNghiem = Integer.parseInt(sc.nextLine().trim());
            
            System.out.print("Nhap chuyen khoa: ");
            String chuyenKhoa = sc.nextLine().trim();
            
            System.out.print("La truong khoa? (true/false): ");
            boolean laTruongKhoa = Boolean.parseBoolean(sc.nextLine().trim().toLowerCase());
            
            System.out.print("Nhap gioi tinh (M/F): ");
            String gioiTinhStr = sc.nextLine().trim();
            char gioiTinh = gioiTinhStr.isEmpty() ? 'M' : gioiTinhStr.charAt(0);
            
            System.out.print("Nhap so dien thoai: ");
            String soDienThoai = sc.nextLine().trim();
            
            System.out.print("Nhap luong co ban: ");
            double luongCoBan = Double.parseDouble(sc.nextLine().trim());
            
            BacSi bsMoi = new BacSi(maBS, tenBS, namKinhNghiem, chuyenKhoa, laTruongKhoa, gioiTinh, soDienThoai, luongCoBan);
            this.add(bsMoi);
            System.out.println("Da them bac si thanh cong!");
        } catch (NumberFormatException e) {
            System.out.println("Loi: Du lieu nhap vao khong hop le!");
        } catch (Exception e) {
            System.out.println("Loi: " + e.getMessage());
        }
    }
    
    // Sua thong tin bac si (nhap tu ban phim)
    public void suaBacSi(Scanner sc) {
        if (this.isEmpty()) {
            System.out.println("Danh sach rong! Vui long doc file truoc.");
            return;
        }
        
        System.out.print("Nhap ma bac si can sua: ");
        String maBS = sc.nextLine().trim();
        
        int pos = this.timBacSiTheoMa(maBS);
        if (pos < 0) {
            System.out.println("Loi: Khong tim thay bac si voi ma " + maBS);
            return;
        }
        
        BacSi bs = this.get(pos);
        System.out.println("Thong tin hien tai:");
        System.out.println("Ma BS: " + bs.getMaBS());
        System.out.println("Ten BS: " + bs.getTenBS());
        System.out.println("Nam kinh nghiem: " + bs.getNamKinhNghiem());
        System.out.println("Chuyen khoa: " + bs.getChuyenKhoa());
        System.out.println("La truong khoa: " + bs.isLaTruongKhoa());
        System.out.println("Gioi tinh: " + bs.getGioiTinh());
        System.out.println("So dien thoai: " + bs.getSoDienThoai());
        System.out.println("Luong co ban: " + bs.getLuongCoBan());
        System.out.println("============================");
        
        try {
            System.out.print("Nhap ten moi (Enter de bo qua): ");
            String tenMoi = sc.nextLine().trim();
            if (!tenMoi.isEmpty()) {
                bs.setTenBS(tenMoi);
            }
            
            System.out.print("Nhap nam kinh nghiem moi (Enter de bo qua): ");
            String namKNStr = sc.nextLine().trim();
            if (!namKNStr.isEmpty()) {
                bs.setNamKinhNghiem(Integer.parseInt(namKNStr));
            }
            
            System.out.print("Nhap chuyen khoa moi (Enter de bo qua): ");
            String chuyenKhoaMoi = sc.nextLine().trim();
            if (!chuyenKhoaMoi.isEmpty()) {
                bs.setChuyenKhoa(chuyenKhoaMoi);
            }
            
            System.out.print("La truong khoa? (true/false, Enter de bo qua): ");
            String laTruongKhoaStr = sc.nextLine().trim();
            if (!laTruongKhoaStr.isEmpty()) {
                bs.setLaTruongKhoa(Boolean.parseBoolean(laTruongKhoaStr.toLowerCase()));
            }
            
            System.out.print("Nhap gioi tinh moi (M/F, Enter de bo qua): ");
            String gioiTinhStr = sc.nextLine().trim();
            if (!gioiTinhStr.isEmpty()) {
                bs.setGioiTinh(gioiTinhStr.charAt(0));
            }
            
            System.out.print("Nhap so dien thoai moi (Enter de bo qua): ");
            String soDienThoaiMoi = sc.nextLine().trim();
            if (!soDienThoaiMoi.isEmpty()) {
                bs.setSoDienThoai(soDienThoaiMoi);
            }
            
            System.out.print("Nhap luong co ban moi (Enter de bo qua): ");
            String luongStr = sc.nextLine().trim();
            if (!luongStr.isEmpty()) {
                bs.setLuongCoBan(Double.parseDouble(luongStr));
            }
            
            System.out.println("Da cap nhat thong tin thanh cong!");
        } catch (NumberFormatException e) {
            System.out.println("Loi: Du lieu nhap vao khong hop le!");
        }
    }
    
    // Xoa bac si (nhap tu ban phim)
    public void xoaBacSiTuBanPhim(Scanner sc) {
        if (this.isEmpty()) {
            System.out.println("Danh sach rong! Vui long doc file truoc.");
            return;
        }
        
        System.out.print("Nhap ten bac si can xoa: ");
        String tenBSCanXoa = sc.nextLine().trim();
        this.xoaBacSi(tenBSCanXoa);
    }
    
    // Tim kiem theo ma (nhap tu ban phim)
    public void timKiemTheoMa(Scanner sc) {
        if (this.isEmpty()) {
            System.out.println("Danh sach rong! Vui long doc file truoc.");
            return;
        }
        
        System.out.print("Nhap ma bac si can tim: ");
        String maBS = sc.nextLine().trim();
        
        System.out.println("============================");
        System.out.println("Ket qua tim kiem:");
        System.out.println("============================");
        this.timKiemVaHienThiTheoMa(maBS);
    }
    
    // Tim kiem theo ten (nhap tu ban phim)
    public void timKiemTheoTen(Scanner sc) {
        if (this.isEmpty()) {
            System.out.println("Danh sach rong! Vui long doc file truoc.");
            return;
        }
        
        System.out.print("Nhap ten bac si can tim: ");
        String tenBS = sc.nextLine().trim();
        
        System.out.println("============================");
        System.out.println("Ket qua tim kiem:");
        System.out.println("============================");
        this.timKiemVaHienThiTheoTen(tenBS);
    }
    
    // Luu danh sach vao file hien tai (neu co)
    public void luuVaoFileHienTai(Scanner sc) {
        if (this.isEmpty()) {
            System.out.println("Danh sach rong! Khong co du lieu de luu.");
            return;
        }
        
        if (tenFileHienTai == null || tenFileHienTai.isEmpty()) {
            System.out.println("Chua co file nao duoc doc. Vui long doc file truoc hoac su dung chuc nang 'Xuat danh sach ra file'.");
            return;
        }
        
        System.out.print("Ban co muon luu danh sach vao file '" + tenFileHienTai + "'? (y/n): ");
        String luaChon = sc.nextLine().trim().toLowerCase();
        if (!luaChon.equals("y") && !luaChon.equals("yes")) {
            System.out.println("Da huy thao tac luu.");
            return;
        }
        
        this.luuVaoFile(tenFileHienTai);
        System.out.println("Da luu thanh cong " + this.size() + " bac si vao file: " + tenFileHienTai);
    }
    
    // Helper method: Luu danh sach vao file
    private void luuVaoFile(String tenFile) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(tenFile))) {
            for (BacSi bs : this) {
                // Ghi theo format: maBS,tenBS,namKinhNghiem,chuyenKhoa,laTruongKhoa,gioiTinh,soDienThoai,luongCoBan
                String line = String.format("%s,%s,%d,%s,%s,%c,%s,%.2f",
                    bs.getMaBS(),
                    bs.getTenBS(),
                    bs.getNamKinhNghiem(),
                    bs.getChuyenKhoa(),
                    bs.isLaTruongKhoa(),
                    bs.getGioiTinh(),
                    bs.getSoDienThoai(),
                    bs.getLuongCoBan());
                bw.write(line);
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Loi khi ghi file: " + e.getMessage());
        }
    }
    
    // Export danh sach ra file
    public void xuatDanhSach(Scanner sc) {
        if (this.isEmpty()) {
            System.out.println("Danh sach rong! Khong co du lieu de export.");
            return;
        }
        
        // Neu co file hien tai, hoi co muon luu vao file do khong
        if (tenFileHienTai != null && !tenFileHienTai.isEmpty()) {
            System.out.print("Ban co muon luu vao file hien tai '" + tenFileHienTai + "'? (y/n, mac dinh la n): ");
            String luaChon = sc.nextLine().trim().toLowerCase();
            if (luaChon.equals("y") || luaChon.equals("yes")) {
                this.luuVaoFile(tenFileHienTai);
                System.out.println("Da luu thanh cong " + this.size() + " bac si vao file: " + tenFileHienTai);
                return;
            }
        }
        
        System.out.print("Nhap ten file de luu (vi du: export.txt): ");
        String tenFile = sc.nextLine().trim();
        
        if (tenFile.isEmpty()) {
            System.out.println("Ten file khong hop le!");
            return;
        }
        
        // Kiem tra file da ton tai chua
        File file = new File(tenFile);
        if (file.exists()) {
            System.out.print("File '" + tenFile + "' da ton tai. Ban co muon ghi de? (y/n): ");
            String luaChon = sc.nextLine().trim().toLowerCase();
            if (!luaChon.equals("y") && !luaChon.equals("yes")) {
                System.out.println("Da huy thao tac export.");
                return;
            }
        }
        
        this.luuVaoFile(tenFile);
        this.tenFileHienTai = tenFile; // Cap nhat ten file hien tai
        System.out.println("Da export thanh cong " + this.size() + " bac si ra file: " + tenFile);
    } 
}
