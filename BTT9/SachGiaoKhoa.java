public class SachGiaoKhoa extends Sach {
    protected String TinhTrang;
    public SachGiaoKhoa(){

    }
     public SachGiaoKhoa(String maSach, String ngayNhap, double donGia,
                        int soLuong, String nhaXuatBan, String tinhTrang) {
        super(maSach, ngayNhap, donGia, soLuong, nhaXuatBan);
        this.TinhTrang = tinhTrang;
    }
    @Override 
    public void Nhap(){
        super.Nhap();

        System.out.println("Tinh trang (moi/cu):");
        TinhTrang = sc.nextLine();
    }
    @Override 
    public double tinhThanhTien(){
        if("moi".equalsIgnoreCase(TinhTrang))
            return soLuong*donGia;
        else
            return soLuong*donGia*0.5;
    }
    public void xuat(){
        super.xuat();
        System.out.println("Tinh trang:"+TinhTrang);
        System.out.println("Thanh tien:"+tinhThanhTien());
    }
}
