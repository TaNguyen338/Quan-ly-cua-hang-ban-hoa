import java.util.ArrayList;

public class QuanLyDonDatHang {
    private ArrayList<DonDatHang> ds = new ArrayList<>();

    public void themDon(DonDatHang d) {
        ds.add(d);
        System.out.println("DA NHAN DON HANG ONLINE: " + d.layMaDon() + " tu " + d.layTenKhach());
    }

    public void hienThiDon() {
        if (ds.isEmpty()) {
            System.out.println("Hien chua co don hang online nao.");
            return;
        }
        System.out.println("\nDANH SACH DON HANG ONLINE");
        System.out.println("Ma don   | Ten khach       | SDT         | Ma hoa   | SL   | Thanh tien       | Trang thai    | NV Giao");
        System.out.println("-------------------------------------------------------------------------------------------------------");
        for (DonDatHang d : ds) {
            System.out.println(d);
        }
    }

    public DonDatHang timDon(String maDon) {
        for (DonDatHang d : ds) {
            if (d.layMaDon().equalsIgnoreCase(maDon)) return d;
        }
        return null;
    }

    public ArrayList<DonDatHang> layDanhSach() { return ds; }
}