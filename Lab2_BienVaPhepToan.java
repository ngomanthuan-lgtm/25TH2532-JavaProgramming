package lab2;

public class Lab2_BienVaPhepToan {
    public static void main(String[] args) {
        System.out.println("=== LAB 2: BIẾN VÀ PHÉP TOÁN - SV: NGÔ MẪN THUẬN (25TH2532) ===");
        
        int a = 15;
        int b = 4;
        
        System.out.println("Số a = " + a + ", Số b = " + b);
        System.out.println("Tổng (a + b) = " + (a + b));
        System.out.println("Hiệu (a - b) = " + (a - b));
        System.out.println("Tích (a * b) = " + (a * b));
        System.out.println("Thương (a / b) = " + ((double) a / b));
        System.out.println("Chia dư (a % b) = " + (a % b));
        
        double chieuDai = 10.5;
        double chieuRong = 5.2;
        System.out.println("\n--- TÍNH CHU VI & DIỆN TÍCH HÌNH CHỮ NHẬT ---");
        System.out.println("Chu vi HCN = " + ((chieuDai + chieuRong) * 2));
        System.out.println("Diện tích HCN = " + (chieuDai * chieuRong));
    }
}