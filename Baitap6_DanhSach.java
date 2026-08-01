package thuchanh;

import java.util.ArrayList;

public class Baitap6_DanhSach {
    public static void main(String[] args) {
        System.out.println("=== BÀI TẬP 6: QUẢN LÝ DANH SÁCH 3 HỌC VIÊN ===");
        
        ArrayList<HOCVIEN> dsHocVien = new ArrayList<>();
        
        // 1. Tạo sẵn 3 học viên trong danh sách
        dsHocVien.add(new HOCVIEN("HV01", "Ngô Mẫn Thuận", 1990, "Nam"));
        dsHocVien.add(new HOCVIEN("HV02", "Trần Thị Mai", 2002, "Nữ"));
        dsHocVien.add(new HOCVIEN("HV03", "Lê Văn Hùng", 1985, "Nam"));
        
        // 2. In ra toàn bộ danh sách học viên
        System.out.println("\n--- DANH SÁCH 3 HỌC VIÊN ---");
        for (HOCVIEN hv : dsHocVien) {
            hv.inThongTin();
        }
        
        // 3. Tìm học viên nhiều tuổi nhất (Năm sinh nhỏ nhất)
        HOCVIEN hvNieuTuoiNhat = dsHocVien.get(0);
        for (HOCVIEN hv : dsHocVien) {
            if (hv.getNamSinh() < hvNieuTuoiNhat.getNamSinh()) {
                hvNieuTuoiNhat = hv;
            }
        }
        
        System.out.println("\n-------------------------------------------");
        System.out.print("👉 HỌC VIÊN NHIỀU TUỔI NHẤT LÀ: ");
        hvNieuTuoiNhat.inThongTin();
    }
}