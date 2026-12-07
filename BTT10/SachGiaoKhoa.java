public class SachGiaoKhoa extends Sach {
    private boolean moi; // true = moi, false = cu

    public SachGiaoKhoa(String maSach, String ngayNhap, double donGia, int soLuong,
                        String nhaXuatBan, boolean moi) {
        super(maSach, ngayNhap, donGia, soLuong, nhaXuatBan);
        this.moi = moi;
        tinhThanhTien();
    }

    @Override
    public double tinhThanhTien() {
        if (moi) {
            thanhTien = soLuong * donGia;
        } else {
            thanhTien = soLuong * donGia * 0.5; // sach cu: 50%
        }
        return thanhTien;
    }

    @Override
    public String toString() {
        return "[Giao khoa] " + super.toString() + ", Tinh trang: " + (moi ? "moi" : "cu");
    }
}
