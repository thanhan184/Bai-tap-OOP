package thanhtoan;

public class ChuyenKhoan implements PhuongThucThanhToan {
    @Override
    public void thanhToan(double tongTien) {
        System.out.println("Tổng tiền: " + tongTien + "đ. Thanh toán qua ví Momo thành công.");
    }
}
