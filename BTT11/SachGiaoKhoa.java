
public class SachGiaoKhoa extends Sach {

    public SachGiaoKhoa(String maSach, String tieuDe,
                        String tacGia, int namXuatBan,
                        int soLuong, double donGia) {

        super(maSach, tieuDe, tacGia,
              namXuatBan, soLuong, donGia);
    }

    @Override
    public String getLoaiSach() {
        return "Sach giao khoa";
    }

    @Override
    public double tinhThanhTien() {
        return getSoLuong() * getDonGia();
    }
}
