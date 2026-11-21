import java.util.ArrayList;
import java.util.Scanner;

class Sach {
    protected String maSach;
    protected int ngay, thang, nam;
    protected double donGia;
    protected int soLuong;
    protected String nhaXuatBan;
    protected static Scanner sc = new Scanner(System.in);

    public Sach() {
    }

    public Sach(String maSach, int ngay, int thang, int nam, double donGia, int soLuong, String nhaXuatBan) {
        this.maSach = maSach;
        this.ngay = ngay;
        this.thang = thang;
        this.nam = nam;
        this.donGia = donGia;
        this.soLuong = soLuong;
        this.nhaXuatBan = nhaXuatBan;
    }

    public double thanhTien() {
        return soLuong * donGia;
    }

    public void nhap() {
        System.out.print("Ma sach: ");
        maSach = sc.nextLine().trim();
        System.out.print("Ngay nhap (ngay): ");
        ngay = Integer.parseInt(sc.nextLine().trim());
        System.out.print("Ngay nhap (thang): ");
        thang = Integer.parseInt(sc.nextLine().trim());
        System.out.print("Ngay nhap (nam): ");
        nam = Integer.parseInt(sc.nextLine().trim());
        System.out.print("Don gia: ");
        donGia = Double.parseDouble(sc.nextLine().trim());
        System.out.print("So luong: ");
        soLuong = Integer.parseInt(sc.nextLine().trim());
        System.out.print("Nha xuat ban: ");
        nhaXuatBan = sc.nextLine().trim();
    }

    public void xuat() {
        System.out.println("Ma sach: " + maSach);
        System.out.printf("Ngay nhap: %02d/%02d/%d%n", ngay, thang, nam);
        System.out.printf("Don gia: %.0f%n", donGia);
        System.out.println("So luong: " + soLuong);
        System.out.println("Nha xuat ban: " + nhaXuatBan);
    }
}

class SachGiaoKhoa extends Sach {
    private String tinhTrang;

    public SachGiaoKhoa() {
    }

    public SachGiaoKhoa(String maSach, int ngay, int thang, int nam, double donGia, int soLuong,
                        String nhaXuatBan, String tinhTrang) {
        super(maSach, ngay, thang, nam, donGia, soLuong, nhaXuatBan);
        this.tinhTrang = tinhTrang;
    }

    @Override
    public double thanhTien() {
        if (tinhTrang.equalsIgnoreCase("moi"))
            return soLuong * donGia;
        return soLuong * donGia * 0.5;
    }

    @Override
    public void nhap() {
        super.nhap();
        do {
            System.out.print("Tinh trang (moi/cu): ");
            tinhTrang = sc.nextLine().trim().toLowerCase();
        } while (!tinhTrang.equals("moi") && !tinhTrang.equals("cu"));
    }

    @Override
    public void xuat() {
        System.out.println("[Sach giao khoa]");
        super.xuat();
        System.out.println("Tinh trang: " + tinhTrang);
        System.out.printf("Thanh tien: %.0f%n", thanhTien());
    }
}

class SachThamKhao extends Sach {
    private double thue;

    public SachThamKhao() {
    }

    public SachThamKhao(String maSach, int ngay, int thang, int nam, double donGia, int soLuong,
                        String nhaXuatBan, double thue) {
        super(maSach, ngay, thang, nam, donGia, soLuong, nhaXuatBan);
        this.thue = thue;
    }

    @Override
    public double thanhTien() {
        return soLuong * donGia + thue;
    }

    @Override
    public void nhap() {
        super.nhap();
        System.out.print("Thue: ");
        thue = Double.parseDouble(sc.nextLine().trim());
    }

    @Override
    public void xuat() {
        System.out.println("[Sach tham khao]");
        super.xuat();
        System.out.printf("Thue: %.0f%n", thue);
        System.out.printf("Thanh tien: %.0f%n", thanhTien());
    }
}

public class BTT9 {
    public static void main(String[] args) {
        ArrayList<Sach> dsSach = new ArrayList<>();

        SachGiaoKhoa sgk = new SachGiaoKhoa("GK01", 15, 9, 2024, 50000, 10, "Giao Duc", "moi");
        dsSach.add(sgk);

        SachThamKhao stk = new SachThamKhao("TK01", 5, 10, 2024, 120000, 3, "Tre", 10000);
        dsSach.add(stk);

        System.out.print("Nhap them 1 sach tu ban phim - loai sach (1 - giao khoa, 2 - tham khao): ");
        int loai = Integer.parseInt(Sach.sc.nextLine().trim());
        Sach sachMoi;
        if (loai == 1) {
            sachMoi = new SachGiaoKhoa();
        } else {
            sachMoi = new SachThamKhao();
        }
        sachMoi.nhap();
        dsSach.add(sachMoi);

        System.out.println("\nDanh sach cac sach:");
        for (Sach sach : dsSach) {
            sach.xuat();
            System.out.println();
        }

        double tongGiaoKhoa = 0, tongThamKhao = 0, tongDonGiaThamKhao = 0;
        int demThamKhao = 0;
        for (Sach sach : dsSach) {
            if (sach instanceof SachGiaoKhoa) {
                tongGiaoKhoa += sach.thanhTien();
            } else if (sach instanceof SachThamKhao) {
                tongThamKhao += sach.thanhTien();
                tongDonGiaThamKhao += sach.donGia;
                demThamKhao++;
            }
        }
        System.out.printf("Tong thanh tien sach giao khoa: %.0f%n", tongGiaoKhoa);
        System.out.printf("Tong thanh tien sach tham khao: %.0f%n", tongThamKhao);

        if (demThamKhao == 0) {
            System.out.println("Khong co sach tham khao.");
        } else {
            System.out.printf("Trung binh cong don gia sach tham khao: %.2f%n", tongDonGiaThamKhao / demThamKhao);
        }

        System.out.print("\nNhap nha xuat ban X: ");
        String x = Sach.sc.nextLine().trim();
        System.out.println("Cac sach giao khoa cua nha xuat ban " + x + ":");
        boolean co = false;
        for (Sach sach : dsSach) {
            if (sach instanceof SachGiaoKhoa && sach.nhaXuatBan.equalsIgnoreCase(x)) {
                sach.xuat();
                System.out.println();
                co = true;
            }
        }
        if (!co) {
            System.out.println("Khong co sach giao khoa cua nha xuat ban " + x);
        }
    }
}
