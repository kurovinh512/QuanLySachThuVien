public class SachThamKhao extends Sach {

    private double thue;

    public SachThamKhao(String maSach, String tenSach,
                        String nhaXuatBan, int namXuatBan,
                        int soLuong, double donGia,
                        double thue) {

        super(maSach, tenSach, nhaXuatBan,
              namXuatBan, soLuong, donGia);

        setThue(thue);
    }

    public double getThue() {
        return thue;
    }

    public void setThue(double thue) {
        if (thue < 0 || thue > 100) {
            throw new IllegalArgumentException(
                "Thue phai tu 0 den 100%."
            );
        }
        this.thue = thue;
    }

    @Override
    public double tinhThanhTien() {
        return getSoLuong() * getDonGia()
                * (1 + thue / 100.0);
    }

    @Override
    public String getLoaiSach() {
        return "STK";
    }

    @Override
    public String toString() {
        return "[Sach tham khao] " + super.toString()
                + String.format(
                    " | Thue: %.2f%% | Thanh tien: %.2f",
                    thue, tinhThanhTien()
                );
    }

    @Override
    public String toFileLine() {
        return String.join("|",
            getLoaiSach(),
            getMaSach(),
            getTenSach(),
            getNhaXuatBan(),
            String.valueOf(getNamXuatBan()),
            String.valueOf(getSoLuong()),
            String.valueOf(getDonGia()),
            String.valueOf(thue)
        );
    }
}