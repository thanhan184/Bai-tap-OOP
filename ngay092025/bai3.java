package ngay092025;

import java.util.*;

class TaiKhoan {
    private String soTaiKhoan;
    private String tenChuTaiKhoan;
    private double soDu;
    private static double laiSuatNam = 0.05; // 5%/năm

    public TaiKhoan(String soTK, String ten, double soDu) {
        this.soTaiKhoan = soTK;
        this.tenChuTaiKhoan = ten;
        this.soDu = soDu;
    }

    public void napTien(double soTien) {
        if (soTien > 0) {
            soDu += soTien;
        }
    }

    public void rutTien(double soTien) {
        if (soTien > 0 && soTien <= soDu) {
            soDu -= soTien;
        } else {
            System.out.println("Không đủ số dư hoặc số tiền không hợp lệ!");
        }
    }

    public void tinhLaiMotThang() {
        soDu += soDu * (laiSuatNam / 12);
    }

    public void hienThi() {
        System.out.println("Số TK: " + soTaiKhoan + ", Chủ TK: " + tenChuTaiKhoan + ", Số dư: " + soDu);
    }

    public double getSoDu() {
        return soDu;
    }

    public String getSoTaiKhoan() {
        return soTaiKhoan;
    }

    public static void thayDoiLaiSuat(double laiSuatMoi) {
        laiSuatNam = laiSuatMoi;
    }

    public static void hienThiLaiSuat() {
        System.out.println("Lãi suất năm hiện tại: " + (laiSuatNam * 100) + "%");
    }
}

public class bai3 {
    public static void main(String[] args) {
        List<TaiKhoan> danhSach = new ArrayList<>();
        danhSach.add(new TaiKhoan("10012510205", "An Văn Thanhf", 5000000));
        danhSach.add(new TaiKhoan("10022015661", "Nguyễn Quang Đức", 8000000));
        danhSach.add(new TaiKhoan("10037454586", "Lê Văn Lương", 3000000));

        danhSach.get(0).napTien(2000);
        danhSach.get(1).rutTien(1000);
        danhSach.get(2).tinhLaiMotThang();

        for (TaiKhoan tk : danhSach) {
            tk.hienThi();
        }

        TaiKhoan.thayDoiLaiSuat(0.06);
        TaiKhoan.hienThiLaiSuat();

        String soCanTim = "1002";
        for (TaiKhoan tk : danhSach) {
            if (tk.getSoTaiKhoan().equals(soCanTim)) {
                System.out.print("Tìm thấy tài khoản: ");
                tk.hienThi();
            }
        }

        danhSach.sort((a, b) -> Double.compare(b.getSoDu(), a.getSoDu()));
        System.out.println("\nDanh sách sau khi sắp xếp theo số dư giảm dần:");
        for (TaiKhoan tk : danhSach) {
            tk.hienThi();
        }
    }
}

