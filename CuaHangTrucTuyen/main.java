import donhang.*;
import sanpham.*;
import thanhtoan.*;
import java.time.LocalDate;

public class main {
    public static void main(String[] args) {
        DonHang donHang = new DonHang();

        SanPham sp1 = new SPDienTu("DT01", "Điện thoại Samsung", 12000000, "IMEI123456", 24);
        SanPham sp2 = new SPThucPham("TP01", "Sữa tươi Vinamilk", 30000, LocalDate.of(2025, 12, 31));

        donHang.themSanPham(sp1);
        donHang.themSanPham(sp2);

        donHang.setPhuongThucThanhToan(new TienMat());

        donHang.checkout();
    }
}
