import java.util.ArrayList;
public class DSSach {
    private ArrayList<Sach> ds = new ArrayList<>();

    public void them(Sach s) {
        ds.add(s);
    }

    public boolean xoa(String maSach) {
        for (int i = 0; i < ds.size(); i++) {
            if (ds.get(i).getMaSach().equalsIgnoreCase(maSach)) {
                ds.remove(i);
                return true;
            }
        }
        return false;
    }

    public boolean capNhat(String maSach, int soLuongMoi, double donGiaMoi) {
        for (Sach s : ds) {
            if (s.getMaSach().equalsIgnoreCase(maSach)) {
                s.setSoLuong(soLuongMoi);
                s.setDonGia(donGiaMoi);
                s.tinhThanhTien(); // tinh lai sau khi sua
                return true;
            }
        }
        return false;
    }

    public void xuat() {
        if (ds.isEmpty()) {
            System.out.println("Danh sach rong.");
            return;
        }
        for (Sach s : ds) {
            System.out.println(s);
        }
           System.out.println("Tong tien tat ca cac sach = " + tongTatCa());
 }

    public void thongKe() {
        int demGK = 0, demTK = 0;
        double tongGK = 0, tongTK = 0;
        for (Sach s : ds) {
            if (s instanceof SachGiaoKhoa) {
                demGK++;
                tongGK += s.getThanhTien();
            } else if (s instanceof SachThamKhao) {
                demTK++;
                tongTK += s.getThanhTien();
            }
        }
        System.out.println("Sach giao khoa: " + demGK + " cuon, tong thanh tien = " + tongGK);
        System.out.println("Sach tham khao: " + demTK + " cuon, tong thanh tien = " + tongTK);
    }
    public double tongTatCa() {
    double tong = 0;
    for (Sach s : ds) {
        tong += s.tinhThanhTien();
    }
    return tong;
}
}
