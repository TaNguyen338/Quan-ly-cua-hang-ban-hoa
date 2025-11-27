import java.util.ArrayList;

public class QuanLyNhanVien {
    private ArrayList<Nguoi> ds = new ArrayList<>();

    public void them(Nguoi nv) {
        ds.add(nv);
        System.out.println("!!! Da them nhan vien: " + nv.layTen());
    }

    public Nguoi tim(String id) {
        for (Nguoi nv : ds) {
            if (nv.layId().equalsIgnoreCase(id)) return nv;
        }
        return null;
    }

    public boolean xoa(String id) {
        Nguoi nv = tim(id);
        if (nv != null) {
            ds.remove(nv);
            System.out.println("!!! Da xoa nhan vien ID: " + id);
            return true;
        }
        System.out.println("!!! Khong tim thay nhan vien ID: " + id);
        return false;
    }

    public boolean capNhatLuong(String id, double luongMoi) {
        Nguoi nv = tim(id);
        if (nv == null) {
            System.out.println("!!! Khong tim thay nhan vien ID: " + id);
            return false;
        }
        if (nv instanceof NhanVienBanHoa bh) {
            bh.datLuongCoBan(luongMoi);
            System.out.println("!!! Da cap nhat luong cho " + bh.layTen());
            return true;
        }
        if (nv instanceof NhanVienGiaoHang gh) {
            gh.datLuongCoBan(luongMoi);
            System.out.println("!!! Da cap nhat luong cho " + gh.layTen());
            return true;
        }
        return false;
    }

    public void hienThi() {
        if (ds.isEmpty()) {
            System.out.println("Chua co nhan vien nao.");
            return;
        }

        System.out.println("\n=== DANH SACH NHAN VIEN ===");
        System.out.println("ID      | Ten                 | Loai             | Luong co ban    | Tong luong");
        System.out.println("--------------------------------------------------------------------------------");

        for (Nguoi n : ds) {
            String loai = (n instanceof NhanVienBanHoa) ? "Ban hoa       " : "Giao hang     ";
            double luongCB = (n instanceof NhanVienBanHoa bh) ? bh.layLuongCoBan() 
                                                             : ((NhanVienGiaoHang)n).layLuongCoBan();

            System.out.printf("%-7s | %-19s | %-16s | %,15.0fđ | %,15.0fđ%n",
                    n.layId(), 
                    n.layTen(), 
                    loai, 
                    luongCB, 
                    n.tinhThanhToan());
        }
        System.out.println("--------------------------------------------------------------------------------");
    }

    public void tinhLuong() {
        if (ds.isEmpty()) {
            System.out.println("!!! Chua co nhan vien de tinh luong.");
            return;
        }
        System.out.println("\n=== BANG LUONG NHAN VIEN ===");
        for (Nguoi nv : ds) {
            System.out.printf("• %s (ID: %s) → %, .0f VND%n",
                    nv.layTen(), nv.layId(), nv.tinhThanhToan());
        }
    }

    public void thongKeTopBanHang() {
        System.out.println("\n=== TOP 3 NHAN VIEN BAN HANG XUAT SAC ===");
        ds.stream()
          .filter(nv -> nv instanceof NhanVienBanHoa)
          .map(nv -> (NhanVienBanHoa) nv)
          .sorted((a, b) -> Double.compare(b.layDoanhSo(), a.layDoanhSo()))
          .limit(3)
          .forEach(nv -> System.out.printf("• %s - Doanh so: %, .0f VND%n",
                  nv.layTen(), nv.layDoanhSo()));
    }

    public ArrayList<Nguoi> layDanhSach() {
        return ds;
    }
}