package sanpham;

public class SPDienTu extends SanPham {
    private String IMEI;
    private int thoiGianBaoHanh; // tháng

    public SPDienTu(String maSanPham, String tenSanPham, double giaTien, String IMEI, int thoiGianBaoHanh) {
        super(maSanPham, tenSanPham, giaTien);
        this.IMEI = IMEI;
        this.thoiGianBaoHanh = thoiGianBaoHanh;
    }

    @Override
    public void hienThiThongTin() {
        System.out.println("Sản phẩm điện tử: " + tenSanPham +
                " | Giá: " + giaTien +
                "đ | IMEI: " + IMEI +
                " | Bảo hành: " + thoiGianBaoHanh + " tháng");
    }
}
