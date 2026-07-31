package lab4;

public class Lab4_HuongDoiTuong {
    public static void main(String[] args) {
        System.out.println("=== LAB 4: OOP - SV: NGÔ MẪN THUẬN (25TH2532) ===");
        
        SinhVien_25TH2532 sv1 = new SinhVien_25TH2532("25TH2532", "Ngô Mẫn Thuận", 9.5, 9.8);
        SinhVien_25TH2532 sv2 = new SinhVien_25TH2532("25TH0001", "Nguyen Van A", 7.5, 8.0);
        
        sv1.hienThiThongTin();
        sv2.hienThiThongTin();
    }
}