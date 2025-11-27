import java.util.ArrayList;
import java.util.Scanner;

public class QuanLySanPham {
    private ArrayList<Hoa> ds = new ArrayList<>();
    private Scanner sc = new Scanner(System.in);

    public void them(Hoa h) {
        ds.add(h);
        System.out.println("Da them san pham: " + h.layMaHoa() + " - " + h.layTen());
    }

    public Hoa timBangMa(String ma) {
        for (Hoa h : ds) {
            if (h.layMaHoa().equalsIgnoreCase(ma.trim())) return h;
        }
        return null;
    }

    public void capNhat() {
        hienThi();
        if (ds.isEmpty()) return;
        System.out.print("Nhap MA HOA can cap nhat: ");
        String ma = sc.nextLine().trim().toUpperCase();
        Hoa h = timBangMa(ma);
        if (h == null) {
            System.out.println("Khong tim thay ma hoa: " + ma);
            return;
        }

        System.out.println("Thong tin hien tai: " + h);
        System.out.print("Ten moi (Enter de giu): ");
        String ten = sc.nextLine();
        if (!ten.isEmpty()) h.datTen(ten);

        System.out.print("Gia moi (Enter de giu): ");
        String giaStr = sc.nextLine();
        if (!giaStr.isEmpty()) h.datGia(Double.parseDouble(giaStr));

        System.out.print("So luong moi (Enter de giu): ");
        String slStr = sc.nextLine();
        if (!slStr.isEmpty()) h.datSoLuong(Integer.parseInt(slStr));

        System.out.println("CAP NHAT THANH CONG!");
    }

    public void xoa() {
        hienThi();
        if (ds.isEmpty()) return;
        System.out.print("Nhap MA HOA can xoa: ");
        String ma = sc.nextLine().trim().toUpperCase();
        Hoa h = timBangMa(ma);
        if (h != null) {
            ds.remove(h);
            System.out.println("DA XOA: " + ma);
        } else {
            System.out.println("Khong tim thay ma: " + ma);
        }
    }

    public void hienThi() {
        if (ds.isEmpty()) {
            System.out.println("!!! Chua co san pham nao.");
            return;
        }
        System.out.println("\n=== DANH SACH SAN PHAM ===");
        System.out.println("Ma      | Ten               | Gia           | SL");
        System.out.println("-----------------------------------------------------");
        for (Hoa h : ds) System.out.println(h);
    }
    // THEM PHUONG THUC BAN HOA THEO MA (QUAN TRONG NHAT!)
    public boolean ban(String maHoa, int soLuong, NhanVienBanHoa nvBan) {
        Hoa h = timBangMa(maHoa);
        if (h == null) {
            System.out.println("Khong tim thay ma hoa: " + maHoa);
            return false;
        }
        if (!h.ban(soLuong)) {
            System.out.println("Khong du so luong! Chi con: " + h.laySoLuong());
            return false;
        }

        double tienBan = soLuong * h.layGia();
        if (nvBan != null) {
            nvBan.themDoanhSo(tienBan);
            System.out.printf("BAN THANH CONG: %d %s (Ma: %s) → %, .0fđ | NV: %s (+%,.0fđ hoa hong)%n",
                    soLuong, h.layTen(), maHoa, tienBan, nvBan.layTen(), tienBan * nvBan.layTyLeHoaHong());
        } else {
            System.out.printf("BAN THANH CONG: %d %s (Ma: %s) → %, .0fđ (Khong tinh hoa hong)%n",
                    soLuong, h.layTen(), maHoa, tienBan);
        }
        return true;
    }
    public ArrayList<Hoa> layDanhSach() { return ds; }
}