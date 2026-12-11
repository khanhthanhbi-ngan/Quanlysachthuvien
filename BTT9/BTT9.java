import java.util.ArrayList;
import java.util.Scanner;

public class BTT9 {

    public static void main(String[] args) {
        Scanner sc = Sach.sc;

        ArrayList<Sach> dsSach = new ArrayList<>();

        int chon;

        do {
            System.out.println("\n===== QUAN LY SACH =====");
            System.out.println("1. Nhap sach giao khoa");
            System.out.println("2. Nhap sach tham khao");
            System.out.println("3. Xuat danh sach sach giao khoa");
            System.out.println("4. Xuat danh sach sach tham khao");
            System.out.println("5. Tong thanh tien sach giao khoa");
            System.out.println("6. Tong thanh tien sach tham khao");
            System.out.println("7. Trung binh don gia sach tham khao");
            System.out.println("8. Sach giao khoa cua nha xuat ban X");
            System.out.println("9. Tong tien tat các sach");
            System.out.println("0. Thoat");
            System.out.print("Chon: ");

            chon = Integer.parseInt(sc.nextLine());   
            switch (chon) {
                case 1:
                        Sach SGK = new SachGiaoKhoa();
                        SGK.Nhap();
                        dsSach.add(SGK);
                    
                    break;
                    
                    case 2:
                        Sach STK = new SachThamKhao();
                        STK.Nhap();
                        dsSach.add(STK);
                    break;
                    case 3:
                        for(Sach s:dsSach){
                            if (s instanceof SachGiaoKhoa) {
                             s.xuat();
                             System.out.println("----------------");   
                            }
                        }
                        break;
                        case 4:
                            for(Sach s : dsSach){
                               if (s instanceof SachThamKhao) {
                                s.xuat();
                                System.out.println("----------------"); 
                               }
                            }
                            break;
                            case 5: {
                                double tongSGK = 0;
                                for (Sach s : dsSach) {
                                    if (s instanceof SachGiaoKhoa) {
                                        tongSGK += s.tinhThanhTien();
                                    }
                                }
                                System.out.println("Tong thanh tien SGK: " + tongSGK);
                                break;
                            }
                            case 6: {
                                double tongSTK = 0;
                                for (Sach s : dsSach) {
                                    if (s instanceof SachThamKhao) {
                                        tongSTK += s.tinhThanhTien();
                                    }
                                }
                                System.out.println("Tong thanh tien STK: " + tongSTK);
                                break;
                            }
                            case 7: {
                                double tongDG = 0;
                                int demSTK = 0;
                                for (Sach s : dsSach) {
                                    if (s instanceof SachThamKhao) {
                                        tongDG += s.getDonGia();
                                        demSTK++;
                                    }
                                }
                                if (demSTK == 0) {
                                    System.out.println("Chua co sach tham khao!");
                                } else {
                                    System.out.println("Trung binh don gia: " + (tongDG / demSTK));
                                }
                                break;
                            }
                                case 8:
                                    System.out.print("Nhap ten nha xuat ban X: ");
                                    String nxbX = sc.nextLine();
                                    for (Sach s : dsSach) {
                                        if (s instanceof SachGiaoKhoa && s.getNhaXuatBan().equalsIgnoreCase(nxbX)) {
                                            s.xuat();
                                            System.out.println("----------------");
                                        }
                                    }
                                    break;
                                case 9:
                                    double tong = 0;
                                    for(Sach s : dsSach){
                                        tong += s.tinhThanhTien();
                                    }
                                    System.out.println("Tong tien tat ca sach: " + tong);
                                    break;

                            case 0:
                                System.out.println("Ket thuc chuong trinh");
                                break;

                            default:
                                System.out.println("Lua chon khong hop le");
                            }
                }while (chon != 0);
                    sc.close();

    }
}