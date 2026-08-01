package thuchanh;

import java.util.Scanner;

public class Baitap3_TheTich {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== BÀI TẬP 3: THỂ TÍCH KHỐI LẬP PHƯƠNG ===");
        
        System.out.print("Nhập độ dài cạnh khối lập phương: ");
        double canh = scanner.nextDouble();
        
        double theTich = Math.pow(canh, 3);
        
        System.out.println("\n-------------------------------------------");
        System.out.println("Thể tích khối lập phương: " + theTich);
        
        scanner.close();
    }
}