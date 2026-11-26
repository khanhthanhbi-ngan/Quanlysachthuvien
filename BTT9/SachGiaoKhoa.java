import java.util.Scanner;

public class SachGiaoKhoa extends Sach {
    protected String TinhTrang;
    protected Scanner sc=new  Scanner(System.in);
    @Override 
    public  void  Nhap(){
        super.Nhap();

        System.out.println("Tinh trang (moi/cu):");
        TinhTrang = sc.nextLine();
    }
    @Override 
    public double thanhTien(){
        if(TinhTrang.equalsIgnoreCase("moi"))
            return soLuong*donGia;
        else
            return soLuong*donGia*0.5;
    }
    public void xuat(){
        super.xuat();
        System.out.println("Tinh trang:"+TinhTrang);
        System.out.println("Thanh tien:"+thanhTien());
    }
    public String getnhaXuatBan(){
        return  nhaXuatBan;
    }
}
