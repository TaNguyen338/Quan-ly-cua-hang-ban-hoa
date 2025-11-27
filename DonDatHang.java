public class DonDatHang {
    private static int dem = 1;
    private String maDon;           
    private String tenKhach;
    private String sdt;
    private String diaChi;
    private String maHoa;
    private int soLuong;
    private double tongTien;
    private String trangThai;       
    private String idNhanVienGiao;  

    public DonDatHang(String tenKhach, String sdt, String diaChi, String maHoa, int soLuong, double tongTien) {
        this.maDon = String.format("DH%03d", dem++);
        this.tenKhach = tenKhach;
        this.sdt = sdt;
        this.diaChi = diaChi;
        this.maHoa = maHoa.toUpperCase();
        this.soLuong = soLuong;
        this.tongTien = tongTien;
        this.trangThai = "Cho xac nhan";
        this.idNhanVienGiao = null;
    }

    public String layMaDon() 
    {
         return maDon; 
    }
    public String layTenKhach() { return tenKhach; }
    public String laySDT() { return sdt; }
    public String layDiaChi() { return diaChi; }
    public String layMaHoa() { return maHoa; }
    public int laySoLuong() { return soLuong; }
    public double layTongTien() { return tongTien; }
    public String layTrangThai() { return trangThai; }
    public String layIdNhanVienGiao() { return idNhanVienGiao; }

    public void ganNhanVienGiao(String id) {
        this.idNhanVienGiao = id;
        this.trangThai = "Dang giao";
    }

    public void hoanThanh() {
        this.trangThai = "Hoan thanh";
    }

    @Override
    public String toString() {
        return String.format("%-8s | %-15s | %-11s | %-8s | %4d | %,15.0fđ | %-12s | %s",
                maDon, tenKhach, sdt, maHoa, soLuong, tongTien, trangThai,
                idNhanVienGiao == null ? "Chua gan" : idNhanVienGiao);
    }
}