import java.util.ArrayList;
import java.util.List;

interface IThanhtien {
    double tinhThanhTien();
}

abstract class Sach implements IThanhtien {
    protected String maSach;
    protected String tenSach;
    protected double donGia;
    protected int soLuong;

    public Sach(String maSach, String tenSach, double donGia, int soLuong) {
        this.maSach = maSach;
        this.tenSach = tenSach;
        this.donGia = donGia;
        this.soLuong = soLuong;
    }

    public String getTenSach() {
        return tenSach;
    }
}

class SachGiaoKhoa extends Sach {
    private boolean laSachMoi; // true: sách mới (100% giá), false: sách cũ (50% giá)

    public SachGiaoKhoa(String maSach, String tenSach, double donGia, int soLuong, boolean laSachMoi) {
        super(maSach, tenSach, donGia, soLuong);
        this.laSachMoi = laSachMoi;
    }

    @Override
    public double tinhThanhTien() {
        double heSo = laSachMoi ? 1.0 : 0.5;
        return soLuong * donGia * heSo;
    }
}

class SachThamKhao extends Sach {
    private double thue; // Ví dụ: 0.05 (5%)

    public SachThamKhao(String maSach, String tenSach, double donGia, int soLuong, double thue) {
        super(maSach, tenSach, donGia, soLuong);
        this.thue = thue;
    }

    @Override
    public double tinhThanhTien() {
        return soLuong * donGia * (1 + thue);
    }
}

public class Main {
    public static double tinhTongTienThuVien(List<Sach> danhSachSach) {
        double tongTien = 0;
        for (Sach sach : danhSachSach) {
            tongTien += sach.tinhThanhTien();
        }
        return tongTien;
    }

    public static void main(String[] args) {
        List<Sach> thuVien = new ArrayList<>();

        thuVien.add(new SachGiaoKhoa("SGK01", "Toán 12", 25000, 3, true));
        thuVien.add(new SachGiaoKhoa("SGK02", "Vật Lý 12", 20000, 2, false));
        thuVien.add(new SachThamKhao("STK01", "Lập trình Java cơ bản", 120000, 2, 0.05));

        for (Sach s : thuVien) {
            System.out.printf("- %s: %.0f VNĐ%n", s.getTenSach(), s.tinhThanhTien());
        }

        double tongTien = tinhTongTienThuVien(thuVien);
        System.out.printf("Tổng tiền tất cả sách trong thư viện: %.0f VNĐ%n", tongTien);
    }
}