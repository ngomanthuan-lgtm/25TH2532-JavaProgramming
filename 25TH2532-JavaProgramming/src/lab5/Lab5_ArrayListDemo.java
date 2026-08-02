package lab5;

import lab4.SinhVien_25TH2532;
import java.util.ArrayList;
import java.util.Collections;

public class Lab5_ArrayListDemo {
    public static void main(String[] args) {
        System.out.println("=== LAB 5: QUẢN LÝ DANH SÁCH ARRAYLIST - SV: NGÔ MẪN THUẬN (25TH2532) ===");
        
        ArrayList<SinhVien_25TH2532> ds = new ArrayList<>();
        
        // 1. Thêm các sinh viên vào ArrayList
        ds.add(new SinhVien_25TH2532("25TH2532", "Ngô Mẫn Thuận", 9.5, 9.8));
        ds.add(new SinhVien_25TH2532("25TH0001", "Trần Văn B", 8.0, 7.5));
        ds.add(new SinhVien_25TH2532("25TH0002", "Lê Thị C", 6.5, 7.0));
        ds.add(new SinhVien_25TH2532("25TH0003", "Phạm Văn D", 9.0, 8.5));
        
        // 2. Xuất toàn bộ danh sách
        System.out.println("\n--- 1. DANH SÁCH BAN ĐẦU TRONG ARRAYLIST ---");
        for (SinhVien_25TH2532 sv : ds) {
            sv.hienThiThongTin();
        }
        
        // 3. Tìm kiếm sinh viên theo MSSV 25TH2532
        System.out.println("\n--- 2. TÌM KIẾM SINH VIÊN THEO MSSV: 25TH2532 ---");
        for (SinhVien_25TH2532 sv : ds) {
            if (sv.getMssv().equalsIgnoreCase("25TH2532")) {
                System.out.print("👉 Tìm thấy sinh viên: ");
                sv.hienThiThongTin();
            }
        }
        
        // 4. Sắp xếp danh sách theo Điểm TB giảm dần
        Collections.sort(ds, (o1, o2) -> Double.compare(o2.tinhDiemTB(), o1.tinhDiemTB()));
        
        System.out.println("\n--- 3. DANH SÁCH SAU KHI SẮP XẾP ĐIỂM TB GIẢM DẦN ---");
        for (SinhVien_25TH2532 sv : ds) {
            sv.hienThiThongTin();
        }
    }
}