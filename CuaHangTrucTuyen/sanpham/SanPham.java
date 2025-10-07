package sanpham;

public abstract class SanPham {
    protected String maSanPham;
    protected String tenSanPham;
    protected double giaTien;

    public SanPham(String maSanPham, String tenSanPham, double giaTien) {
        this.maSanPham = maSanPham;
        this.tenSanPham = tenSanPham;
        this.giaTien = giaTien;
    }

    public double getGiaTien() {
        return giaTien;
    }

    public String getTenSanPham() {
        return tenSanPham;
    }

    public abstract void hienThiThongTin();
}
