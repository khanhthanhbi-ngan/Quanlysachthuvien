import java.util.ArrayList;
import java.util.Scanner;
import java.time.LocalDate;

public class Sach {
    protected String maSach;
    protected LocalDate ngayNhap;
    protected double donGia;
    protected int soLuong;
    protected String nhaXuatBan;
    protected Scanner sc=new  Scanner(System.in);	

   public void Nhap()
   {
    System.out.println("Ma sach:");
    maSach=sc.nextLine();

    System.out.println("Ngay nhap(nam-thang-ngay)");
    ngayNhap = LocalDate.parse(sc.nextLine());

    System.out.println("Don gia:");
    donGia = Double.parseDouble(sc.nextLine());

    System.out.println("So luong:");
    soLuong = Integer.parseInt(sc.nextLine());

    System.out.println("Nha xuat ban:");
    nhaXuatBan = sc.nextLine();
    }
    public void xuat(){
        System.out.println("Ma sach:"+maSach);
        System.out.println("Ngay nhap: "+ngayNhap);
        System.out.println("Don gia: "+donGia);
        System.out.println("so luong "+soLuong);
        System.out.println("Nha xuat ban: "+nhaXuatBan);
    }
    public double thanhTien() {
        return 0;
    }
}
