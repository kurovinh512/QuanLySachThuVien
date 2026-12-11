
public class Test {

    public static void main(String[] args) {

        DSSach ds = new DSSach();

        // Tao sach giao khoa
        SachGiaoKhoa sach1 = new SachGiaoKhoa(
            "SGK01", "Toan 12",
            "Nguyen Van A", 2024, 10, 20000
        );

        SachGiaoKhoa sach2 = new SachGiaoKhoa(
            "SGK02", "Ngu Van 12",
            "Tran Van B", 2023, 5, 30000
        );

        // Tao sach tham khao
        SachThamKhao sach3 = new SachThamKhao(
            "STK01", "Lap trinh Java",
            "Le Van C", 2022, 8, 50000
        );

        SachThamKhao sach4 = new SachThamKhao(
            "STK02", "Co so du lieu",
            "Pham Van D", 2021, 6, 60000
        );

        // Them sach vao danh sach
        ds.themSach(sach1);
        ds.themSach(sach2);
        ds.themSach(sach3);
        ds.themSach(sach4);

        // Hien thi danh sach
        System.out.println("\n===== DANH SACH SACH =====");
        ds.hienThiDanhSach();

        // Thong ke
        System.out.println("\n===== THONG KE =====");
        ds.thongKe();

        // Tinh tong tien
        System.out.println("\n===== TONG TIEN THU VIEN =====");

        System.out.printf(
            "Tong tien: %.0f VND%n",
            ds.tinhTongTien()
        );
    }
}
