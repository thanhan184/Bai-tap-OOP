package ngay092025;

class SinhVien {
    private String maSV;
    private String hoTen;
    private int tuoi;
    private static int tongSoSV = 0; 

    public SinhVien(String maSV, String hoTen, int tuoi) {
        this.maSV = maSV;
        this.hoTen = hoTen;
        this.tuoi = tuoi;
        tongSoSV++;
    }

    public void hienThi() {
        System.out.println("Mã SV: " + maSV + ", Họ tên: " + hoTen + ", Tuổi: " + tuoi);
    }

    public static void hienThiTongSV() {
        System.out.println("Tổng số sinh viên: " + tongSoSV);
    }
}

public class bai2 {
    public static void main(String[] args) {
        SinhVien sv1 = new SinhVien("B24DCCC224", "An Văn Thành", 20);
        SinhVien sv2 = new SinhVien("B24DCCC112", "Nguyễn Quang Đức", 21);

        sv1.hienThi();
        sv2.hienThi();

        SinhVien.hienThiTongSV();
    }
}
