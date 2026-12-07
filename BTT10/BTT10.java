import java.util.Scanner;
public class BTT10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DSSach dss = new DSSach();
        int chon;

        do {
            System.out.println("\n===== QUAN LY SACH THU VIEN =====");
            System.out.println("1. Them sach giao khoa");
            System.out.println("2. Them sach tham khao");
            System.out.println("3. Xoa sach theo ma");
            System.out.println("4. Cap nhat so luong, don gia");
            System.out.println("5. Xuat danh sach");
            System.out.println("6. Thong ke theo loai sach");
            System.out.println("0. Thoat");
            System.out.print("Chon: ");
            chon = Integer.parseInt(sc.nextLine().trim());

            switch (chon) {
                case 1: {
                    System.out.print("Ma sach: ");
                    String ma = sc.nextLine();
                    System.out.print("Ngay nhap: ");
                    String ngay = sc.nextLine();
                    System.out.print("Don gia: ");
                    double gia = Double.parseDouble(sc.nextLine());
                    System.out.print("So luong: ");
                    int sl = Integer.parseInt(sc.nextLine());
                    System.out.print("Nha xuat ban: ");
                    String nxb = sc.nextLine();
                    System.out.print("Tinh trang (1 = moi, 0 = cu): ");
                    boolean moi = sc.nextLine().trim().equals("1");
                    dss.them(new SachGiaoKhoa(ma, ngay, gia, sl, nxb, moi));
                    System.out.println("Da them.");
                    break;
                }
                case 2: {
                    System.out.print("Ma sach: ");
                    String ma = sc.nextLine();
                    System.out.print("Ngay nhap: ");
                    String ngay = sc.nextLine();
                    System.out.print("Don gia: ");
                    double gia = Double.parseDouble(sc.nextLine());
                    System.out.print("So luong: ");
                    int sl = Integer.parseInt(sc.nextLine());
                    System.out.print("Nha xuat ban: ");
                    String nxb = sc.nextLine();
                    System.out.print("Thue: ");
                    double thue = Double.parseDouble(sc.nextLine());
                    dss.them(new SachThamKhao(ma, ngay, gia, sl, nxb, thue));
                    System.out.println("Da them.");
                    break;
                }
                case 3: {
                    System.out.print("Nhap ma sach can xoa: ");
                    String ma = sc.nextLine();
                    System.out.println(dss.xoa(ma) ? "Da xoa." : "Khong tim thay ma sach.");
                    break;
                }
                case 4: {
                    System.out.print("Nhap ma sach can cap nhat: ");
                    String ma = sc.nextLine();
                    System.out.print("So luong moi: ");
                    int sl = Integer.parseInt(sc.nextLine());
                    System.out.print("Don gia moi: ");
                    double gia = Double.parseDouble(sc.nextLine());
                    System.out.println(dss.capNhat(ma, sl, gia) ? "Da cap nhat." : "Khong tim thay ma sach.");
                    break;
                }
                case 5:
                    dss.xuat();
                    break;
                case 6:
                    dss.thongKe();
                    break;
                case 0:
                    System.out.println("Tam biet!");
                    break;
                default:
                    System.out.println("Lua chon khong hop le.");
            }
        } while (chon != 0);

        sc.close();
    }
}
