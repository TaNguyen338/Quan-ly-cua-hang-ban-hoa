public class NhanVienBanHoa extends Nguoi {
    private double luongCoBan;
    private double doanhSoBan = 0;
    private double tyLeHoaHong;

    public NhanVienBanHoa(String ten, String id, double luongCoBan, double tyLeHoaHong) {
        super(ten, id);
        this.luongCoBan = luongCoBan;
        this.tyLeHoaHong = tyLeHoaHong;
    }

    public void themDoanhSo(double soTien) {
        this.doanhSoBan += soTien;
    }

    public void datLuongCoBan(double luongCoBan) {
        this.luongCoBan = luongCoBan;
    }

    public double layLuongCoBan() 
    { 
        return luongCoBan; 
    }
    public double layTyLeHoaHong() 
    { 
        return tyLeHoaHong; 

    }
    public double layDoanhSo() 
    { 
        return doanhSoBan; 
    }

    @Override
    public double tinhThanhToan() 
    {
        return luongCoBan + (doanhSoBan * tyLeHoaHong);
    }

    @Override
    public String toString() 
    {
        return super.toString() + ", Loai: Nhan vien ban hoa, Luong co ban: " + 
               String.format("%,.0f", luongCoBan) + "đ, Luong tong: " + 
               String.format("%,.0f", tinhThanhToan()) + "đ";
    }
}