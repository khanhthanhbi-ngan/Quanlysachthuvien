import java.util.Scanner;

public class SachThamKhao extends Sach{
    protected double thue;
    protected Scanner sc=new  Scanner(System.in);

    @Override 
    public  void Nhap(){
        super.Nhap();
        System.out.println("Thue:");
        thue = Double.parseDouble(sc.nextLine());
    }
    @Override 
    public  double thanhTien(){
        return soLuong * donGia + thue;
    }
    @Override
    public void xuat() {
        super.xuat();
        System.out.println("Thue: " + thue);
        System.out.println("Thanh tien: " + thanhTien());
    }
}
