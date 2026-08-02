package thuchanh;

import java.util.Scanner;

public class Baitap2_ChuviDT {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== BÀI TẬP 2: CHU VI, DIỆN TÍCH & CẠNH NHỎ HCN ===");
        
        System.out.print("Nhập chiều dài hình chữ nhật: ");
        double dai = scanner.nextDouble();
        
        System.out.print("Nhập chiều rộng hình chữ nhật: ");
        double rong = scanner.nextDouble();
        
        double chuVi = (dai + rong) * 2;
        double dienTich = dai * rong;
        double canhNho = Math.min(dai, rong);
        
        System.out.println("\n-------------------------------------------");
        System.out.println("Chu vi hình chữ nhật: " + chuVi);
        System.out.println("Diện tích hình chữ nhật: " + dienTich);
        System.out.println("Cạnh nhỏ nhất của HCN: " + canhNho);
        
        scanner.close();
    }
}