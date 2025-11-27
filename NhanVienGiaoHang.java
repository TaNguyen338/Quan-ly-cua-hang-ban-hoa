public class NhanVienGiaoHang extends Nguoi {
    private double luongCoBan;
    private int soDonGiao = 0;
    private double thuongMoiDon;

    public NhanVienGiaoHang(String ten, String id, double luongCoBan, double thuongMoiDon) {
        super(ten, id);
        this.luongCoBan = luongCoBan;
        this.thuongMoiDon = thuongMoiDon;
    }

    public void themDonGiao(int soLuong) {
        this.soDonGiao += soLuong;
    }

    public void datLuongCoBan(double luongCoBan) {
        this.luongCoBan = luongCoBan;
    }

    public double layLuongCoBan() { return luongCoBan; }
    public double layThuongMoiDon() { return thuongMoiDon; }

    @Override
    public double tinhThanhToan() {
        return luongCoBan + (soDonGiao * thuongMoiDon);
    }

    @Override
    public String toString() {
        return super.toString() + ", Loai: Nhan vien giao hang, Luong co ban: " + 
               String.format("%,.0f", luongCoBan) + "đ, Luong tong: " + 
               String.format("%,.0f", tinhThanhToan()) + "đ";
    }
}