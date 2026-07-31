package lab4;

public class SinhVien_25TH2532 {
    private String mssv;
    private String hoTen;
    private double diemJava;
    private double diemMobile;

    public SinhVien_25TH2532() {}

    public SinhVien_25TH2532(String mssv, String hoTen, double diemJava, double diemMobile) {
        this.mssv = mssv;
        this.hoTen = hoTen;
        this.diemJava = diemJava;
        this.diemMobile = diemMobile;
    }

    public String getMssv() { return mssv; }
    public String getHoTen() { return hoTen; }
    
    public double tinhDiemTB() {
        return (diemJava + diemMobile) / 2.0;
    }

    public void hienThiThongTin() {
        System.out.println("MSSV: " + mssv + " | Họ tên: " + hoTen + 
                           " | Đ.Java: " + diemJava + " | Đ.Mobile: " + diemMobile + 
                           " | Đ.TB: " + String.format("%.2f", tinhDiemTB()));
    }
}