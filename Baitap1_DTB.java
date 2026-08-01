package thuchanh;

import java.util.Scanner;

public class Baitap1_DTB {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== BÀI TẬP 1: TÍNH ĐIỂM TRUNG BÌNH - SV: NGÔ MẪN THUẬN (25TH2532) ===");
        
        System.out.print("Nhập họ và tên sinh viên: ");
        String hoTen = scanner.nextLine();
        
        System.out.print("Nhập điểm trung bình: ");
        double diemTB = scanner.nextDouble();
        
        System.out.println("\n-------------------------------------------");
        System.out.println("Họ và tên sinh viên: " + hoTen);
        System.out.println("Điểm trung bình: " + String.format("%.2f", diemTB) + " điểm");
        
        scanner.close();
    }
}