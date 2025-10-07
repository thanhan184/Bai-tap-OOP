package donhang;

import java.util.*;
import sanpham.*;
import thanhtoan.*;

public class DonHang {
    private List<SanPham> danhSachSanPham = new ArrayList<>();
    private PhuongThucThanhToan phuongThucThanhToan;

    public void themSanPham(SanPham sanPham) {
        danhSachSanPham.add(sanPham);
    }

    public double tinhTongTien() {
        double tong = 0;
        for (SanPham sp : danhSachSanPham) {
            tong += sp.getGiaTien();
        }
        return tong;
    }

    public void setPhuongThucThanhToan(PhuongThucThanhToan pt) {
        this.phuongThucThanhToan = pt;
    }

    public void hienThiSanPham() {
        for (SanPham sp : danhSachSanPham) {
            sp.hienThiThongTin();
        }
    }

    public void checkout() {
        double tongTien = tinhTongTien();
        System.out.println("----- Thông tin đơn hàng -----");
        hienThiSanPham();
        System.out.println("Tổng tiền cần thanh toán: " + tongTien + "đ");

        if (phuongThucThanhToan != null) {
            phuongThucThanhToan.thanhToan(tongTien);
        } else {
            System.out.println("Chưa chọn phương thức thanh toán!");
        }
    }
}
