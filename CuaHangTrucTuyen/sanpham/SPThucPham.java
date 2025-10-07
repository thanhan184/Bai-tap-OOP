package sanpham;

import java.time.LocalDate;

public class SPThucPham extends SanPham {
    private LocalDate hanSuDung;

    public SPThucPham(String maSanPham, String tenSanPham, double giaTien, LocalDate hanSuDung) {
        super(maSanPham, tenSanPham, giaTien);
        this.hanSuDung = hanSuDung;
    }

    @Override
    public void hienThiThongTin() {
        System.out.println("Sản phẩm thực phẩm: " + tenSanPham +
                " | Giá: " + giaTien +
                "đ | Hạn sử dụng: " + hanSuDung);
    }
}
