import java.io.*;

public class XuLyFile {
    private static final String FILE_HOA = "hoa.txt";
    private static final String FILE_NHANVIEN = "nhanvien.txt";

    // ==================== LƯU & TẢI SẢN PHẨM (HOA) ====================
    public static void luuHoa(QuanLySanPham qlsp) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE_HOA))) {
            for (Hoa h : qlsp.layDanhSach()) {
                pw.println(h.layTen() + "," + h.layGia() + "," + h.laySoLuong());
                    }
                    System.out.println("!!! Da luu danh sach hoa vao " + FILE_HOA);
        } catch (IOException e) {
            System.out.println("!!! Loi khi luu hoa: " + e.getMessage());
        }
    }

    public static void taiHoa(QuanLySanPham qlsp) {
        File f = new File(FILE_HOA);
        if (!f.exists()) {
            System.out.println("→ File " + FILE_HOA + " chua ton tai, bo qua tai hoa.");
            return;
        }
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 4) {
                    String maHoa = parts[0].trim();
                    String ten = parts[1].trim();
                    double gia = Double.parseDouble(parts[2].trim());
                    int sl = Integer.parseInt(parts[3].trim());
                    qlsp.them(new Hoa(maHoa, ten, gia, sl));
                }
            }
            System.out.println("!!! Da tai hoa tu file.");
        } catch (Exception e) {
            System.out.println("!!! Loi khi doc file hoa: " + e.getMessage());
        }
    }

    // ==================== LƯU & TẢI NHÂN VIÊN ====================
    public static void luuNV(QuanLyNhanVien qlnv) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE_NHANVIEN))) {
            for (Nguoi nv : qlnv.layDanhSach()) {
                if (nv instanceof NhanVienBanHoa bh) {
                    // 1 = nhân viên bán hoa
                    pw.println("1," + bh.layTen() + "," + bh.layId() + "," + 
                               bh.layLuongCoBan() + "," + bh.layTyLeHoaHong());
                } else if (nv instanceof NhanVienGiaoHang gh) {
                    // 2 = nhân viên giao hàng
                    pw.println("2," + gh.layTen() + "," + gh.layId() + "," + 
                               gh.layLuongCoBan() + "," + gh.layThuongMoiDon());
                }
            }
            System.out.println("!!! Da luu danh sach nhan vien vao " + FILE_NHANVIEN);
        } catch (IOException e) {
            System.out.println("!!! Loi khi luu nhan vien: " + e.getMessage());
        }
    }

    public static void taiNV(QuanLyNhanVien qlnv) {
        File f = new File(FILE_NHANVIEN);
        if (!f.exists()) {
            System.out.println("→ File " + FILE_NHANVIEN + " chua ton tai, bo qua tai nhan vien.");
            return;
        }
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.split(",");
                if (p.length == 5) {
                    int loai = Integer.parseInt(p[0].trim());
                    String ten = p[1].trim();
                    String id = p[2].trim();
                    double luong = Double.parseDouble(p[3].trim());
                    double thamSo = Double.parseDouble(p[4].trim());

                    if (loai == 1) {
                        // Nhân viên bán hoa: thamSo = tỷ lệ hoa hồng
                        qlnv.them(new NhanVienBanHoa(ten, id, luong, thamSo));
                    } else if (loai == 2) {
                        // Nhân viên giao hàng: thamSo = thưởng mỗi đơn
                        qlnv.them(new NhanVienGiaoHang(ten, id, luong, thamSo));
                    }
                }
            }
            System.out.println("!!! Da tai nhan vien tu file.");
        } catch (Exception e) {
            System.out.println("!!! Loi khi doc file nhan vien: " + e.getMessage());
        }
    }
}