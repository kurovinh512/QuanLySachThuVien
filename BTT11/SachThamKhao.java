
public class SachThamKhao extends Sach {

    public SachThamKhao(String maSach, String tieuDe,
                        String tacGia, int namXuatBan,
                        int soLuong, double donGia) {

        super(maSach, tieuDe, tacGia,
              namXuatBan, soLuong, donGia);
    }

    @Override
    public String getLoaiSach() {
        return "Sach tham khao";
    }

    @Override
    public double tinhThanhTien() {
        return getSoLuong() * getDonGia();
    }
}
