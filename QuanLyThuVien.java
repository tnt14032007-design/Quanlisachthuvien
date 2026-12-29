import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

interface ITinhTien {
    double tinhThanhTien();
}

abstract class Sach implements ITinhTien {
    private String ma, ten, nxb;
    private int nam, soLuong;
    private double donGia;

    Sach(String ma, String ten, String nxb, int nam, int soLuong, double donGia) {
        setMa(ma); setTen(ten); setNxb(nxb); setNam(nam); setSoLuong(soLuong); setDonGia(donGia);
    }

    boolean hopLe = true;

    void baoLoi(String loi) {
        System.out.println(loi);
        hopLe = false;
    }

    public String getMa() { return ma; }
    public String getTen() { return ten; }
    public String getNxb() { return nxb; }
    public int getNam() { return nam; }
    public int getSoLuong() { return soLuong; }
    public double getDonGia() { return donGia; }

    public void setMa(String ma) {
        if (!ma.isEmpty() && !ma.contains(";")) this.ma = ma;
        else baoLoi("Ma sach khong hop le");
    }
    public void setTen(String ten) {
        if (!ten.isEmpty() && !ten.contains(";")) this.ten = ten;
        else baoLoi("Ten sach khong hop le");
    }
    public void setNxb(String nxb) {
        if (!nxb.isEmpty() && !nxb.contains(";")) this.nxb = nxb;
        else baoLoi("NXB khong hop le");
    }
    public void setNam(int nam) {
        if (nam >= 1900 && nam <= 2100) this.nam = nam;
        else baoLoi("Nam khong hop le");
    }
    public void setSoLuong(int soLuong) {
        if (soLuong > 0) this.soLuong = soLuong;
        else baoLoi("So luong phai > 0");
    }
    public void setDonGia(double donGia) {
        if (donGia > 0) this.donGia = donGia;
        else baoLoi("Don gia phai > 0");
    }

    @Override
    public abstract double tinhThanhTien();

    @Override
    public String toString() {
        return ma + ";" + ten + ";" + nxb + ";" + nam + ";" + soLuong + ";" + donGia;
    }
}

class SachGiaoKhoa extends Sach {
    private boolean moi;

    SachGiaoKhoa(String ma, String ten, String nxb, int nam, int sl, double gia, boolean moi) {
        super(ma, ten, nxb, nam, sl, gia);
        this.moi = moi;
    }

    @Override
    public double tinhThanhTien() { return getSoLuong() * getDonGia() * (moi ? 1 : 0.5); }

    @Override
    public String toString() { return "GK;" + super.toString() + ";" + moi; }
}

class SachThamKhao extends Sach {
    private double thue;

    SachThamKhao(String ma, String ten, String nxb, int nam, int sl, double gia, double thue) {
        super(ma, ten, nxb, nam, sl, gia);
        if (thue >= 0) this.thue = thue;
        else baoLoi("Thue khong duoc am");
    }

    @Override
    public double tinhThanhTien() { return getSoLuong() * getDonGia() * (1 + thue / 100); }

    @Override
    public String toString() { return "TK;" + super.toString() + ";" + thue; }
}

class DSSach {
    private ArrayList<Sach> ds = new ArrayList<>();

    void them(Sach s) {
        if (s == null || !s.hopLe) System.out.println("Khong them duoc sach");
        else if (tim(s.getMa()) != null) System.out.println("Trung ma sach");
        else ds.add(s);
    }

    Sach tim(String ma) {
        for (Sach s : ds)
            if (s.getMa().equalsIgnoreCase(ma)) return s;
        return null;
    }

    void xoa(String ma) {
        Sach s = tim(ma);
        if (s != null) ds.remove(s);
        else System.out.println("Khong tim thay sach");
    }

    void thay(Sach cu, Sach moi) {
        if (moi != null && moi.hopLe) ds.set(ds.indexOf(cu), moi);
        else System.out.println("Khong sua duoc sach");
    }

    void hienThi() {
        if (ds.isEmpty()) System.out.println("Danh sach rong");
        for (Sach s : ds) System.out.println(s + " => Thanh tien: " + s.tinhThanhTien());
    }

    void thongKe() {
        double gk = 0, tk = 0, giaTK = 0;
        int soTK = 0;
        for (Sach s : ds) {
            if (s instanceof SachGiaoKhoa) gk += s.tinhThanhTien();
            else { tk += s.tinhThanhTien(); giaTK += s.getDonGia(); soTK++; }
        }
        System.out.println("Tong GK: " + gk + " | Tong TK: " + tk + " | Tat ca: " + (gk + tk));
        System.out.println("TB don gia TK: " + (soTK == 0 ? 0 : giaTK / soTK));
    }

    void xuatGKTheoNXB(String nxb) {
        boolean co = false;
        for (Sach s : ds)
            if (s instanceof SachGiaoKhoa && s.getNxb().equalsIgnoreCase(nxb)) {
                System.out.println(s);
                co = true;
            }
        if (!co) System.out.println("Khong co sach giao khoa cua NXB nay");
    }

    void ghiFile() throws IOException {
        try (BufferedWriter w = new BufferedWriter(new FileWriter("SACH.TXT"))) {
            for (Sach s : ds) { w.write(s.toString()); w.newLine(); }
        }
    }

    void docFile() throws IOException {
        try (BufferedReader r = new BufferedReader(new FileReader("SACH.TXT"))) {
            ds.clear();
            String dong;
            while ((dong = r.readLine()) != null) {
                try {
                    them(taoSach(dong.split(";", -1)));
                } catch (NumberFormatException e) {
                    System.out.println("Bo qua dong loi: " + dong);
                }
            }
        }
    }

    static Sach taoSach(String[] p) {
        if (p.length != 8) return null;
        int nam = Integer.parseInt(p[4]), sl = Integer.parseInt(p[5]);
        double gia = Double.parseDouble(p[6]);
        if (p[0].equals("TK"))
            return new SachThamKhao(p[1], p[2], p[3], nam, sl, gia, Double.parseDouble(p[7]));
        else if (p[0].equals("GK") && (p[7].equals("true") || p[7].equals("false")))
            return new SachGiaoKhoa(p[1], p[2], p[3], nam, sl, gia, Boolean.parseBoolean(p[7]));
        else
            return null;
    }
}

public class QuanLyThuVien {
    static Scanner sc = new Scanner(System.in);
    static String nhap(String nhan) {
        System.out.print(nhan + ": ");
        return sc.nextLine().trim();
    }

    static Sach nhapSach(String loai, String ma) {
        String[] p = {loai, ma, nhap("Ten"), nhap("NXB"), nhap("Nam"), nhap("So luong"), nhap("Don gia"),
                nhap(loai.equals("GK") ? "Sach moi (true/false)" : "Thue (%)")};
        return DSSach.taoSach(p);
    }

    public static void main(String[] args) {
        DSSach ds = new DSSach();
        String chon;
        do {
            System.out.println("\n1.Them 2.Sua 3.Xoa 4.Tim 5.Hien thi 6.Thong ke 7.SGK theo NXB 8.Ghi file 9.Doc file 0.Thoat");
            chon = nhap("Chon");
            try {
                switch (chon) {
                    case "1": ds.them(nhapSach(nhap("Loai (GK/TK)").toUpperCase(), nhap("Ma"))); break;
                    case "2":
                        Sach cu = ds.tim(nhap("Ma can sua"));
                        if (cu != null)
                            ds.thay(cu, nhapSach(cu instanceof SachGiaoKhoa ? "GK" : "TK", cu.getMa()));
                        else System.out.println("Khong tim thay sach");
                        break;
                    case "3": ds.xoa(nhap("Ma can xoa")); break;
                    case "4":
                        Sach s = ds.tim(nhap("Ma can tim"));
                        if (s != null) System.out.println(s);
                        else System.out.println("Khong tim thay sach");
                        break;
                    case "5": ds.hienThi(); break;
                    case "6": ds.thongKe(); break;
                    case "7": ds.xuatGKTheoNXB(nhap("NXB")); break;
                    case "8": ds.ghiFile(); System.out.println("Da ghi file"); break;
                    case "9": ds.docFile(); System.out.println("Da doc file"); break;
                    case "0": break;
                    default: System.out.println("Lua chon khong hop le");
                }
            } catch (NumberFormatException | IOException e) {
                System.out.println("Loi: " + e.getMessage());
            }
        } while (!chon.equals("0"));
    }
}
