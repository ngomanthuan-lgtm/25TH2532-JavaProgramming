package thuchanh;

import java.util.Scanner;

public class Baitap5_HocVien {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== BÀI TẬP 5: NHẬP VÀ IN THÔNG TIN HỌC VIÊN ===");
        
        HOCVIEN hv = new HOCVIEN();
        hv.nhapThongTin(scanner);
        
        System.out.println("\n-------------------------------------------");
        System.out.println("👉 THÔNG TIN HỌC VIÊN VỪA NHẬP:");
        hv.inThongTin();
        
        scanner.close();
    }
}