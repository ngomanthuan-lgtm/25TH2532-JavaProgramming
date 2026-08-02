package thuchanh;

import java.util.Scanner;

public class HOCVIEN {
    private String maHV;
    private String hoTen;
    private int namSinh;
    private String gioiTinh;

    public HOCVIEN() {}

    public HOCVIEN(String maHV, String hoTen, int namSinh, String gioiTinh) {
        this.maHV = maHV;
        this.hoTen = hoTen;
        this.namSinh = namSinh;
        this.gioiTinh = gioiTinh;
    }

    public String getMaHV() { return maHV; }
    public void setMaHV(String maHV) { this.maHV = maHV; }

    public String getHoTen() { return hoTen; }
    public void setHoTen(String hoTen) { this.hoTen = hoTen; }

    public int getNamSinh() { return namSinh; }
    public void setNamSinh(int namSinh) { this.namSinh = namSinh; }

    public String getGioiTinh() { return gioiTinh; }
    public void setGioiTinh(String gioiTinh) { this.gioiTinh = gioiTinh; }

    public int getTuoi() {
        return 2026 - namSinh;
    }

    public void nhapThongTin(Scanner scanner) {
        System.out.print("Nhập Mã học viên: ");
        this.maHV = scanner.nextLine();
        System.out.print("Nhập Họ tên đầy đủ: ");
        this.hoTen = scanner.nextLine();
        System.out.print("Nhập Năm sinh: ");
        this.namSinh = Integer.parseInt(scanner.nextLine());
        System.out.print("Nhập Giới tính (Nam/Nữ): ");
        this.gioiTinh = scanner.nextLine();
    }

    public void inThongTin() {
        System.out.println("Mã HV: " + maHV + " | Họ tên: " + hoTen + 
                           " | Năm sinh: " + namSinh + " (Tuổi: " + getTuoi() + ")" +
                           " | Giới tính: " + gioiTinh);
    }
}