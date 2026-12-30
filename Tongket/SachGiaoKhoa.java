public class SachGiaoKhoa extends Sach {

    private String tinhTrang;

    public SachGiaoKhoa(String maSach, String tenSach,
                        String nhaXuatBan, int namXuatBan,
                        int soLuong, double donGia,
                        String tinhTrang) {

        super(maSach, tenSach, nhaXuatBan,
              namXuatBan, soLuong, donGia);

        setTinhTrang(tinhTrang);
    }

    public String getTinhTrang() {
        return tinhTrang;
    }

    public void setTinhTrang(String tinhTrang) {
        if (tinhTrang == null ||
            !(tinhTrang.equalsIgnoreCase("Moi") ||
              tinhTrang.equalsIgnoreCase("Cu"))) {

            throw new IllegalArgumentException(
                "Tinh trang chi nhan Moi hoac Cu."
            );
        }

        this.tinhTrang =
            tinhTrang.equalsIgnoreCase("Moi") ? "Moi" : "Cu";
    }

    @Override
    public double tinhThanhTien() {
        return getSoLuong() * getDonGia()
                * (tinhTrang.equals("Moi") ? 1.0 : 0.5);
    }

    @Override
    public String getLoaiSach() {
        return "SGK";
    }

    @Override
    public String toString() {
        return "[Sach giao khoa] " + super.toString()
                + " | Tinh trang: " + tinhTrang
                + String.format(" | Thanh tien: %.2f",
                                tinhThanhTien());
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
            tinhTrang
        );
    }
}