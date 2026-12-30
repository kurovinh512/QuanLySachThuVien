import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class DSSach {

    private ArrayList<Sach> danhSach = new ArrayList<>();

    // Them sach
    public void themSach(Sach sach) throws Exception {
        if (sach == null) {
            throw new IllegalArgumentException("Sach khong hop le.");
        }

        if (timTheoMa(sach.getMaSach()) != null) {
            throw new Exception("Ma sach da ton tai!");
        }

        danhSach.add(sach);
    }

    // Tim sach theo ma
    public Sach timTheoMa(String ma) {
        for (Sach s : danhSach) {
            if (s.getMaSach().equalsIgnoreCase(ma.trim())) {
                return s;
            }
        }
        return null;
    }

    // Sua thong tin sach
    public void suaSach(String ma, String ten, String nxb,
                        int nam, int soLuong, double donGia)
                        throws Exception {

        Sach s = timTheoMa(ma);

        if (s == null) {
            throw new Exception("Khong tim thay sach!");
        }

        s.setTenSach(ten);
        s.setNhaXuatBan(nxb);
        s.setNamXuatBan(nam);
        s.setSoLuong(soLuong);
        s.setDonGia(donGia);
    }

    // Xoa sach
    public void xoaSach(String ma) throws Exception {
        Sach s = timTheoMa(ma);

        if (s == null) {
            throw new Exception("Khong tim thay sach!");
        }

        danhSach.remove(s);
    }

    // Hien thi danh sach
    public void hienThiTatCa() {
        if (danhSach.isEmpty()) {
            System.out.println("Danh sach sach dang rong.");
            return;
        }

        for (Sach s : danhSach) {
            System.out.println(s);
        }
    }

    // Tim va hien thi sach
    public void timVaHienThi(String ma) throws Exception {
        Sach s = timTheoMa(ma);

        if (s == null) {
            throw new Exception("Khong tim thay sach!");
        }

        System.out.println(s);
    }

    // Tinh tong tien tat ca sach
    public double tongTienTatCa() {
        double tong = 0;

        for (Sach s : danhSach) {
            tong += s.tinhThanhTien();
        }

        return tong;
    }

    // Tinh tong tien theo loai sach
    public double tongTienTheoLoai(String loai) {
        double tong = 0;

        for (Sach s : danhSach) {
            if (s.getLoaiSach().equalsIgnoreCase(loai)) {
                tong += s.tinhThanhTien();
            }
        }

        return tong;
    }

    // Trung binh don gia sach tham khao
    public double trungBinhDonGiaSachThamKhao() {
        double tong = 0;
        int dem = 0;

        for (Sach s : danhSach) {
            if (s instanceof SachThamKhao) {
                tong += s.getDonGia();
                dem++;
            }
        }

        if (dem == 0) {
            return 0;
        }

        return tong / dem;
    }

    // Xuat sach giao khoa theo nha xuat ban
    public void xuatSGKTheoNXB(String nxb) {
        boolean timThay = false;

        for (Sach s : danhSach) {
            if (s instanceof SachGiaoKhoa &&
                s.getNhaXuatBan().equalsIgnoreCase(nxb.trim())) {

                System.out.println(s);
                timThay = true;
            }
        }

        if (!timThay) {
            System.out.println(
                "Khong co sach giao khoa cua NXB nay."
            );
        }
    }

    // Ghi du lieu vao file
    public void ghiFile(String tenFile) throws IOException {

        try (BufferedWriter bw =
             new BufferedWriter(new FileWriter(tenFile))) {

            for (Sach s : danhSach) {
                bw.write(s.toFileLine());
                bw.newLine();
            }
        }
    }

    // Doc du lieu tu file
    public void docFile(String tenFile) throws IOException {

        List<Sach> docDuoc = new ArrayList<>();

        try (BufferedReader br =
             new BufferedReader(new FileReader(tenFile))) {

            String line;
            int soDong = 0;

            while ((line = br.readLine()) != null) {
                soDong++;

                if (line.trim().isEmpty()) {
                    continue;
                }

                try {
                    String[] p = line.split("\\|", -1);

                    if (p.length != 8) {
                        throw new IllegalArgumentException(
                            "Sai so truong du lieu."
                        );
                    }

                    String loai = p[0];
                    String ma = p[1];
                    String ten = p[2];
                    String nxb = p[3];

                    int nam = Integer.parseInt(p[4]);
                    int sl = Integer.parseInt(p[5]);
                    double gia = Double.parseDouble(p[6]);

                    Sach s;

                    if (loai.equalsIgnoreCase("SGK")) {

                        s = new SachGiaoKhoa(
                            ma, ten, nxb, nam, sl, gia, p[7]
                        );

                    } else if (loai.equalsIgnoreCase("STK")) {

                        s = new SachThamKhao(
                            ma, ten, nxb, nam, sl, gia,
                            Double.parseDouble(p[7])
                        );

                    } else {
                        throw new IllegalArgumentException(
                            "Loai sach khong hop le."
                        );
                    }

                    boolean trung = false;

                    for (Sach old : docDuoc) {
                        if (old.getMaSach()
                               .equalsIgnoreCase(s.getMaSach())) {
                            trung = true;
                            break;
                        }
                    }

                    if (trung) {
                        throw new IllegalArgumentException(
                            "Ma sach bi trung."
                        );
                    }

                    docDuoc.add(s);

                } catch (RuntimeException ex) {
                    System.out.println(
                        "Bo qua dong " + soDong + ": "
                        + ex.getMessage()
                    );
                }
            }
        }

        danhSach.clear();
        danhSach.addAll(docDuoc);
    }

    public int getSoLuongSach() {
        return danhSach.size();
    }
}