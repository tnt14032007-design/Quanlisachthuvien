public class SachThamKhao extends Sach {
    private double thue;

    public SachThamKhao(String maSach, String ngayNhap, double donGia, int soLuong,
                        String nhaXuatBan, double thue) {
        super(maSach, ngayNhap, donGia, soLuong, nhaXuatBan);
        this.thue = thue;
        tinhThanhTien();
    }

    @Override
    public double tinhThanhTien() {
        thanhTien = soLuong * donGia + thue;
        return thanhTien;
    }

    @Override
    public String toString() {
        return "[Tham khao] " + super.toString() + ", Thue: " + thue;
    }
}
