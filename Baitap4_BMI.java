package thuchanh;

import java.util.Scanner;

public class Baitap4_BMI {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== BÀI TẬP 4: TÍNH CHỈ SỐ BMI (NGƯỜI CHÂU Á) ===");
        
        System.out.print("Nhập cân nặng (kg): ");
        double canNang = scanner.nextDouble();
        
        System.out.print("Nhập chiều cao (m) (ví dụ: 1.70): ");
        double chieuCao = scanner.nextDouble();
        
        double bmi = canNang / (chieuCao * chieuCao);
        
        String tinhTrang = "";
        if (bmi < 18.5) {
            tinhTrang = "Gầy (Thiếu cân)";
        } else if (bmi < 23.0) {
            tinhTrang = "Bình thường";
        } else if (bmi < 25.0) {
            tinhTrang = "Thừa cân";
        } else if (bmi < 30.0) {
            tinhTrang = "Béo phì độ I";
        } else {
            tinhTrang = "Béo phì độ II";
        }
        
        System.out.println("\n-------------------------------------------");
        System.out.println("Chỉ số BMI của bạn: " + String.format("%.2f", bmi));
        System.out.println("Tình trạng cơ thể: " + tinhTrang);
        
        scanner.close();
    }
}