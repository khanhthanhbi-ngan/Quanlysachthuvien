import java.util.ArrayList;
import java.util.Scanner;
import java.time.LocalDate;

abstract class Sach implements IThanhtien {
    protected String maSach;
    protected LocalDate ngayNhap;
    protected double donGia;
    protected int soLuong;
    protected String nhaXuatBan;
    protected static Scanner sc=new  Scanner(System.in);
    public Sach	(){

    }
    public Sach(String maSach, String ngayNhap, double donGia,
                int soLuong, String nhaXuatBan) {
        this.maSach = maSach;
        this.ngayNhap = LocalDate.parse(ngayNhap);
        this.donGia = donGia;
        this.soLuong = soLuong;
        this.nhaXuatBan = nhaXuatBan;
    }
    public double getDonGia() {
        return donGia;
    }

    public String getNhaXuatBan() {
        return nhaXuatBan;
    }
    @Override
    public abstract double tinhThanhTien();
    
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
}
