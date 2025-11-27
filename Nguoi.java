public abstract class Nguoi {
    protected String ten;
    protected String id;

    public Nguoi(String ten, String id) {
        this.ten = ten;
        this.id = id;
    }

    public String layTen() { return ten; }
    public String layId() { return id; }

    public abstract double tinhThanhToan();

    @Override
    public String toString() {
        return "Ten: " + ten + ", ID: " + id;
    }
}