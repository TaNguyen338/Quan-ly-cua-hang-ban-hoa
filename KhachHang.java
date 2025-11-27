public class KhachHang  extends Nguoi {
    private double tongChiTieu;

    public KhachHang(String ten, String id) {
        super(ten, id);
        this.tongChiTieu = 0;
    }

    public void themMuaHang(double soTien) {
        this.tongChiTieu += soTien;
    }

    @Override
    public double tinhThanhToan() {
        return tongChiTieu;
    }

    @Override
    public String toString() {
        return super.toString() + ", Loai: Khach hang, Tong chi tieu: " + tinhThanhToan() + " VND";
    }
}