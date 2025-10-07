package thanhtoan;

public class TienMat implements PhuongThucThanhToan {
    @Override
    public void thanhToan(double tongTien) {
        System.out.println("Tổng tiền: " + tongTien + "đ. Thanh toán bằng tiền mặt thành công.");
    }
}
