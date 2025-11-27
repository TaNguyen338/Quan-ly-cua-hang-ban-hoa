public class Hoa {
    private String maHoa;
    private String ten;
    private double gia;
    private int soLuong;

    public Hoa(String maHoa, String ten, double gia, int soLuong) {
        this.maHoa = maHoa.toUpperCase();
        this.ten = ten;
        this.gia = gia;
        this.soLuong = soLuong;
    }

    // Getter
    public String layMaHoa() { return maHoa; }
    public String layTen() { return ten; }
    public double layGia() { return gia; }
    public int laySoLuong() { return soLuong; }

    // Setter để cập nhật
    public void datTen(String ten) { this.ten = ten; }
    public void datGia(double gia) { this.gia = gia; }
    public void datSoLuong(int soLuong) { this.soLuong = soLuong; }

    public boolean ban(int sl) {
        if (soLuong >= sl) {
            soLuong -= sl;
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        return String.format("%-8s | %-18s | %,12.0fđ | %,4d", 
                            maHoa, ten, gia, soLuong);
    }
}