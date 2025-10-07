package thanhtoan;

public class TheTinDung implements PhuongThucThanhToan {
    @Override
    public void thanhToan(double tongTien) {
        System.out.println("Tổng tiền: " + tongTien + "đ. Thanh toán bằng thẻ tín dụng thành công.");
    }
}
