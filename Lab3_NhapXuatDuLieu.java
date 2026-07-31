package lab3;

import java.util.Scanner;

public class Lab3_NhapXuatDuLieu {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== LAB 3: NHẬP XUẤT DỮ LIỆU - SV: NGÔ MẪN THUẬN (25TH2532) ===");
        
        System.out.print("Nhập họ và tên sinh viên: ");
        String hoTen = scanner.nextLine();
        
        System.out.print("Nhập MSSV: ");
        String mssv = scanner.nextLine();
        
        System.out.print("Nhập điểm môn Java: ");
        double diemJava = scanner.nextDouble();
        
        System.out.print("Nhập điểm môn Di động: ");
        double diemMobile = scanner.nextDouble();
        
        double diemTB = (diemJava + diemMobile) / 2.0;
        
        System.out.println("\n-------------------------------------------");
        System.out.println("Họ và tên: " + hoTen + " | MSSV: " + mssv);
        System.out.println("Điểm trung bình: " + String.format("%.2f", diemTB));
        System.out.println("Xếp loại: " + (diemTB >= 8.5 ? "Giỏi 🌟" : (diemTB >= 6.5 ? "Khá 👍" : "Trung bình 👌")));
        
        scanner.close();
    }
}