import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class Main {

    private static final Scanner sc = new Scanner(System.in);
    private static final DSSach ds = new DSSach();

    private static final String FILE_NAME = "SACH.TXT";

    public static void main(String[] args) {

        // Doc du lieu khi mo chuong trinh
        if (new File(FILE_NAME).exists()) {
            try {
                ds.docFile(FILE_NAME);

                System.out.println(
                    "Da doc " + ds.getSoLuongSach()
                    + " sach tu file."
                );

            } catch (IOException e) {
                System.out.println(
                    "Loi doc file: " + e.getMessage()
                );
            }
        }

        int chon;

        do {
            inMenu();

            chon = nhapSoNguyen("Chon chuc nang: ");

            try {

                switch (chon) {

                    case 1:
                        themSach();
                        break;

                    case 2:
                        suaSach();
                        break;

                    case 3:
                        xoaSach();
                        break;

                    case 4:
                        timSach();
                        break;

                    case 5:
                        ds.hienThiTatCa();
                        break;

                    case 6:
                        thongKe();
                        break;

                    case 7:
                        System.out.print("Nhap ten NXB: ");
                        ds.xuatSGKTheoNXB(sc.nextLine());
                        break;

                    case 8:
                        ds.ghiFile(FILE_NAME);
                        System.out.println(
                            "Da ghi du lieu vao SACH.TXT"
                        );
                        break;

                    case 9:
                        ds.docFile(FILE_NAME);
                        System.out.println(
                            "Da nap du lieu tu SACH.TXT"
                        );
                        break;

                    case 0:
                        ds.ghiFile(FILE_NAME);
                        System.out.println(
                            "Da luu du lieu. Ket thuc chuong trinh!"
                        );
                        break;

                    default:
                        System.out.println(
                            "Lua chon khong hop le."
                        );
                }

            } catch (Exception e) {

                System.out.println(
                    "Thong bao loi: " + e.getMessage()
                );
            }

        } while (chon != 0);
    }

    // Menu
    private static void inMenu() {

        System.out.println("\n========== QUAN LY THU VIEN ==========");

        System.out.println("1. Them sach");
        System.out.println("2. Sua thong tin sach");
        System.out.println("3. Xoa sach");
        System.out.println("4. Tim sach theo ma");
        System.out.println("5. Hien thi danh sach");
        System.out.println("6. Thong ke tien sach");
        System.out.println("7. Xuat sach giao khoa theo NXB");
        System.out.println("8. Ghi du lieu vao SACH.TXT");
        System.out.println("9. Doc du lieu tu SACH.TXT");
        System.out.println("0. Luu va thoat");

        System.out.println("======================================");
    }

    // Them sach
    private static void themSach() throws Exception {

        System.out.print("Loai sach (1-SGK, 2-STK): ");
        int loai = nhapSoNguyen("");

        String ma = nhapChuoi("Ma sach: ");
        String ten = nhapChuoi("Ten sach: ");
        String nxb = nhapChuoi("Nha xuat ban: ");

        int nam = nhapSoNguyen("Nam xuat ban: ");
        int sl = nhapSoNguyen("So luong: ");

        double gia = nhapSoThuc("Don gia: ");

        Sach s;

        if (loai == 1) {

            String tinhTrang =
                nhapChuoi("Tinh trang (Moi/Cu): ");

            s = new SachGiaoKhoa(
                ma, ten, nxb, nam, sl, gia, tinhTrang
            );

        } else if (loai == 2) {

            double thue = nhapSoThuc("Thue (%): ");

            s = new SachThamKhao(
                ma, ten, nxb, nam, sl, gia, thue
            );

        } else {

            throw new IllegalArgumentException(
                "Loai sach khong hop le."
            );
        }

        ds.themSach(s);

        System.out.println("Them sach thanh cong.");
    }

    // Sua sach
    private static void suaSach() throws Exception {

        String ma = nhapChuoi("Nhap ma sach can sua: ");

        String ten = nhapChuoi("Ten moi: ");
        String nxb = nhapChuoi("NXB moi: ");

        int nam = nhapSoNguyen("Nam xuat ban moi: ");
        int sl = nhapSoNguyen("So luong moi: ");

        double gia = nhapSoThuc("Don gia moi: ");

        ds.suaSach(ma, ten, nxb, nam, sl, gia);

        System.out.println("Cap nhat thanh cong.");
    }

    // Xoa sach
    private static void xoaSach() throws Exception {

        String ma = nhapChuoi("Nhap ma sach can xoa: ");

        ds.xoaSach(ma);

        System.out.println("Xoa sach thanh cong.");
    }

    // Tim sach
    private static void timSach() throws Exception {

        String ma = nhapChuoi("Nhap ma sach can tim: ");

        ds.timVaHienThi(ma);
    }

    // Thong ke
    private static void thongKe() {

        System.out.printf(
            "Tong tien SGK: %.2f%n",
            ds.tongTienTheoLoai("SGK")
        );

        System.out.printf(
            "Tong tien STK: %.2f%n",
            ds.tongTienTheoLoai("STK")
        );

        System.out.printf(
            "Tong tien tat ca: %.2f%n",
            ds.tongTienTatCa()
        );

        System.out.printf(
            "Trung binh don gia sach tham khao: %.2f%n",
            ds.trungBinhDonGiaSachThamKhao()
        );
    }

    // Nhap chuoi
    private static String nhapChuoi(String thongBao) {

        System.out.print(thongBao);

        return sc.nextLine().trim();
    }

    // Nhap so nguyen
    private static int nhapSoNguyen(String thongBao) {

        while (true) {

            try {

                System.out.print(thongBao);

                return Integer.parseInt(
                    sc.nextLine().trim()
                );

            } catch (NumberFormatException e) {

                System.out.println(
                    "Vui long nhap mot so nguyen."
                );
            }
        }
    }

    // Nhap so thuc
    private static double nhapSoThuc(String thongBao) {

        while (true) {

            try {

                System.out.print(thongBao);

                double x = Double.parseDouble(
                    sc.nextLine().trim()
                );

                if (x < 0) {

                    System.out.println(
                        "Gia tri khong duoc am."
                    );

                    continue;
                }

                return x;

            } catch (NumberFormatException e) {

                System.out.println(
                    "Vui long nhap mot so."
                );
            }
        }
    }
}