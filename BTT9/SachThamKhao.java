public class SachThamKhao extends Sach{
    protected double thue;
    public SachThamKhao(){
        super();
    }
    public SachThamKhao(String maSach, String ngayNhap, double donGia,
                        int soLuong, String nhaXuatBan, double thue) {
        super(maSach, ngayNhap, donGia, soLuong, nhaXuatBan);
        this.thue = thue;
    }
    @Override 
    public void Nhap(){
        super.Nhap();
        System.out.println("Thue:");
        thue = Double.parseDouble(sc.nextLine());
    }
    @Override 
    public  double tinhThanhTien(){
        return soLuong * donGia + thue;
    }
    @Override
    public void xuat() {
        super.xuat();
        System.out.println("Thue: " + thue);
        System.out.println("Thanh tien: " + tinhThanhTien());
    }
}
