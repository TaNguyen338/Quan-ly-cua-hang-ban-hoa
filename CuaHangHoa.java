import java.util.Scanner;

public class CuaHangHoa {
    private static final QuanLySanPham sp = new QuanLySanPham();
    private static final QuanLyNhanVien nv = new QuanLyNhanVien();
    private static final QuanLyDonDatHang donHang = new QuanLyDonDatHang();
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        XuLyFile.taiHoa(sp);
        XuLyFile.taiNV(nv);

        while (true) {
            System.out.println("\n==================================");
            System.out.println("     QUAN LY CUA HANG HOA");
            System.out.println("==================================");
            System.out.println("1. Quan ly san pham");
            System.out.println("2. Quan ly nhan vien");
            System.out.println("3. Ban hoa");
            System.out.println("4. Thong ke & bang luong");
            System.out.println("5. Dat hoa online (khach hang)");
            System.out.println("6. Xu ly don hang online");
            System.out.println("7. Thoat chuong trinh");
            System.out.print("Chon (1-7): ");

            int chon = nhapSo(1, 7);

            switch (chon) {
                case 1 -> quanLySanPham();
                case 2 -> quanLyNhanVien();
                case 3 -> banHoa();
                case 4 -> thongKe();
                case 5 -> datHoaOnline();
                case 6 -> xuLyDonHang();
                case 7 -> {
                    XuLyFile.luuHoa(sp);
                    XuLyFile.luuNV(nv);
                    System.out.println("Da luu du lieu. Hen gap lai!");
                    return;
                }
            }
        }
    }

    private static void quanLySanPham() {
        while (true) {
            System.out.println("\n=========================");
            System.out.println("    QUAN LY SAN PHAM");
            System.out.println("=========================");
            System.out.println("1. Them san pham moi");
            System.out.println("2. Xem danh sach");
            System.out.println("3. CAP NHAT san pham");
            System.out.println("4. XOA san pham");
            System.out.println("5. Quay lai");
            System.out.print("Chon (1-5): ");
            int c = nhapSo(1, 5);
            if (c == 1) {
                System.out.print("Ma hoa (VD: H001): ");
                String ma = sc.nextLine().toUpperCase();
                System.out.print("Ten hoa: ");
                String ten = sc.nextLine();
                System.out.print("Gia ban: ");
                double gia = Double.parseDouble(sc.nextLine());
                System.out.print("So luong nhap kho: ");
                int sl = Integer.parseInt(sc.nextLine());
                sp.them(new Hoa(ma, ten, gia, sl));
                System.out.println("Da them thanh cong!");
            } else if (c == 2) sp.hienThi();
            else if (c == 3) sp.capNhat();
            else if (c == 4) sp.xoa();
            else return;
        }
    }

    private static void quanLyNhanVien() {
        while (true) {
            System.out.println("\n========================================");
            System.out.println("        QUAN LY NHAN VIEN");
            System.out.println("========================================");
            System.out.println("1. Them nhan vien ban hoa");
            System.out.println("2. Them nhan vien giao hang");
            System.out.println("3. CAP NHAT luong co ban");
            System.out.println("4. XOA nhan vien");
            System.out.println("5. Xem danh sach");
            System.out.println("6. Quay lai");
            System.out.print("Chon (1-6): ");
            int c = nhapSo(1, 6);

            if (c == 1) {
                System.out.print("Ten: ");
                String ten = sc.nextLine();
                System.out.print("ID (VD: BH001): ");
                String id = sc.nextLine().toUpperCase();
                System.out.print("Luong co ban: ");
                double luong = Double.parseDouble(sc.nextLine());
                System.out.print("Ty le hoa hong (%): ");
                double hl = Double.parseDouble(sc.nextLine()) / 100;
                nv.them(new NhanVienBanHoa(ten, id, luong, hl));
                System.out.println("Da them nhan vien ban hoa!");
            } else if (c == 2) {
                System.out.print("Ten: ");
                String ten = sc.nextLine();
                System.out.print("ID (VD: GH001): ");
                String id = sc.nextLine().toUpperCase();
                System.out.print("Luong co ban: ");
                double luong = Double.parseDouble(sc.nextLine());
                System.out.print("Thuong moi don: ");
                double thuong = Double.parseDouble(sc.nextLine());
                nv.them(new NhanVienGiaoHang(ten, id, luong, thuong));
                System.out.println("Da them nhan vien giao hang!");
            } else if (c == 3) {
                nv.hienThi();
                System.out.print("Nhap ID can cap nhat luong: ");
                String id = sc.nextLine().toUpperCase();
                System.out.print("Luong moi (Enter = giu nguyen): ");
                String input = sc.nextLine().trim();
                if (!input.isEmpty()) {
                    double luong = Double.parseDouble(input);
                    nv.capNhatLuong(id, luong);
                }
            } else if (c == 4) {
                nv.hienThi();
                System.out.print("Nhap ID can xoa: ");
                nv.xoa(sc.nextLine().toUpperCase());
            } else if (c == 5) nv.hienThi();
            else return;
        }
    }

    private static void banHoa() {
        if (sp.layDanhSach().isEmpty()) { System.out.println("Chua co san pham!"); return; }
        sp.hienThi();
        System.out.print("\nMa hoa can ban: ");
        String ma = sc.nextLine().toUpperCase();
        Hoa h = sp.timBangMa(ma);
        if (h == null) { System.out.println("Khong tim thay!"); return; }
        System.out.print("So luong: ");
        int sl = Integer.parseInt(sc.nextLine());
        if (sl > h.laySoLuong()) { System.out.println("Chi con " + h.laySoLuong() + " bo!"); return; }
        System.out.print("ID nhan vien ban (Enter neu khong): ");
        String id = sc.nextLine().toUpperCase();
        NhanVienBanHoa nvb = id.isEmpty() ? null : (NhanVienBanHoa) nv.tim(id);
        sp.ban(ma, sl, nvb);
        System.out.println("BAN HOA THANH CONG! Thanh tien: " + String.format("%,.0f", sl * h.layGia()) + "d");
    }

    private static void datHoaOnline() {
        System.out.println("\n==================================");
        System.out.println("       DAT HOA ONLINE");
        System.out.println("==================================");
        sp.hienThi();
        System.out.print("Ten khach hang: ");
        String ten = sc.nextLine();
        System.out.print("So dien thoai: ");
        String sdt = sc.nextLine();
        System.out.print("Dia chi giao hang: ");
        String diaChi = sc.nextLine();
        System.out.print("Ma hoa muon mua: ");
        String maHoa = sc.nextLine().toUpperCase();

        Hoa h = sp.timBangMa(maHoa);
        if (h == null || h.laySoLuong() == 0) { System.out.println("Het hang!"); return; }
        System.out.print("So luong: ");
        int sl = Integer.parseInt(sc.nextLine());
        if (sl > h.laySoLuong()) { System.out.println("Chi con " + h.laySoLuong() + " bo!"); return; }

        double tong = sl * h.layGia();
        DonDatHang d = new DonDatHang(ten, sdt, diaChi, maHoa, sl, tong);
        donHang.themDon(d);
        System.out.println("CAM ON BAN DA DAT HANG! Ma don: " + d.layMaDon());
        System.out.println("Tong tien: " + String.format("%,.0f", tong) + "d");
    }

    private static void xuLyDonHang() {
        while (true) {
            donHang.hienThiDon();
            if (donHang.layDanhSach().isEmpty()) {
                System.out.println("Khong co don hang nao can xu ly.");
                return;
            }
            System.out.print("\nNhap ma don can giao (Enter de thoat): ");
            String maDon = sc.nextLine().toUpperCase().trim();
            if (maDon.isEmpty()) return;

            DonDatHang d = donHang.timDon(maDon);
            if (d == null || !d.layTrangThai().equals("Cho xac nhan")) {
                System.out.println("Don khong hop le hoac da xu ly!");
                continue;
            }

            Hoa h = sp.timBangMa(d.layMaHoa());
            System.out.printf("KHACH: %s | SDT: %s | SP: %s x %d = %,.0fd%n",
                    d.layTenKhach(), d.laySDT(), h != null ? h.layTen() : "Da xoa", d.laySoLuong(), d.layTongTien());

            NhanVienGiaoHang shipper = null;
            while (shipper == null) {
                System.out.print("NHAP ID NHAN VIEN GIAO HANG: ");
                String id = sc.nextLine().toUpperCase().trim();
                if (id.isEmpty()) continue;
                Nguoi nvFound = nv.tim(id);
                if (nvFound instanceof NhanVienGiaoHang) {
                    shipper = (NhanVienGiaoHang) nvFound;
                    System.out.println("Da chon: " + shipper.layTen());
                } else {
                    System.out.println("ID sai hoac khong phai shipper!");
                }
            }

            System.out.print("XAC NHAN GIAO DON? (yes): ");
            if (!sc.nextLine().trim().equalsIgnoreCase("yes")) {
                System.out.println("Da huy!");
                continue;
            }

            if (h != null && h.laySoLuong() >= d.laySoLuong()) {
                h.ban(d.laySoLuong());
                d.ganNhanVienGiao(shipper.layId());
                shipper.themDonGiao(1);
                System.out.println("\nGIAO DON THANH CONG! Da cong 1 don + thuong cho " + shipper.layTen() + "!\n");
            } else {
                System.out.println("HET HANG – Khong the giao don!");
            }
        }
    }

    private static void thongKe() {
        System.out.println("\n=====================================");
        System.out.println("        TONG QUAN CUA HANG");
        System.out.println("=====================================");
        sp.hienThi();
        System.out.println();
        nv.hienThi();
        System.out.println();
        nv.thongKeTopBanHang();
        System.out.println();
        nv.tinhLuong();
    }

    private static int nhapSo(int min, int max) {
        while (true) {
            try {
                int n = Integer.parseInt(sc.nextLine());
                if (n >= min && n <= max) return n;
                System.out.print("Nhap tu " + min + " den " + max + ": ");
            } catch (Exception e) {
                System.out.print("Sai dinh dang! Nhap lai: ");
            }
        }
    }
}