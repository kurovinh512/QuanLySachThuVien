
import java.util.ArrayList;

public class DSSach {

    private ArrayList<Sach> danhSach = new ArrayList<>();

    // Them sach
    public void themSach(Sach sach) {
        danhSach.add(sach);
        System.out.println("Them sach thanh cong!");
    }

    // Hien thi danh sach
    public void hienThiDanhSach() {
        for (Sach sach : danhSach) {
            sach.hienThiThongTin();
            System.out.println("-----------------------");
        }
    }

    // Tinh tong tien tat ca sach
    public double tinhTongTien() {
        double tongTien = 0;

        for (Sach sach : danhSach) {
            tongTien += sach.tinhThanhTien();
        }

        return tongTien;
    }

    // Dem so luong tung loai sach
    public void thongKe() {
        int demGiaoKhoa = 0;
        int demThamKhao = 0;

        for (Sach sach : danhSach) {
            if (sach instanceof SachGiaoKhoa) {
                demGiaoKhoa++;
            } else if (sach instanceof SachThamKhao) {
                demThamKhao++;
            }
        }

        System.out.println("Sach giao khoa: " + demGiaoKhoa);
        System.out.println("Sach tham khao: " + demThamKhao);
        System.out.println("Tong so sach: " + danhSach.size());
    }
}
