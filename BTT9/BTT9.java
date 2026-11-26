
import java.util.ArrayList;
import java.util.Scanner;

public class BTT9 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<SachGiaoKhoa> dsSGK = new ArrayList<>();
        ArrayList<SachThamKhao> dsSTK = new ArrayList<>();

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
            System.out.println("0. Thoat");
            System.out.print("Chon: ");

            chon = Integer.parseInt(sc.nextLine());   
            switch (chon) {
                case 1:
                    System.out.println("Nhap so sach giao khoa: ");
                    int n = Integer.parseInt(sc.nextLine());

                    for (int i = 0; i < n; i++) {
                        System.out.println("Sach giao khoa thu " + (i + 1));
                        SachGiaoKhoa s = new SachGiaoKhoa();
                        s.Nhap();
                        dsSGK.add(s);
                    }
                    break;
                    
                    case 2:
                        System.out.print("Nhap so sach tham khao: ");
                    int m = Integer.parseInt(sc.nextLine());

                    for (int i = 0; i < m; i++) {
                        System.out.println("Sach tham khao thu " + (i + 1));
                        SachThamKhao s = new SachThamKhao();
                        s.Nhap();
                        dsSTK.add(s);
                    }
                    break;
                    case 3:
                        for(SachGiaoKhoa s:dsSGK){
                            s.xuat();
                            System.out.println("----------------");
                        }
                        break;
                        case 4:
                            for(SachThamKhao s : dsSTK){
                                s.xuat();
                                System.out.println("----------------");
                            }
                            break;
                            case 5:
                            double tongSGK = 0;
                            for (SachGiaoKhoa s : dsSGK) 
                                tongSGK += s.thanhTien();

                            System.out.println("Tong thanh tien SGK: "+tongSGK);
                            break;
                            case 6:
                                double tongstk = 0;
                                for(SachThamKhao s : dsSTK)
                                    tongstk += s.thanhTien();
                                System.out.println("Tong thanh tien STK: "+tongstk);
                                break;
                            case 7:
                                double tongDG = 0;
                                for (SachThamKhao s : dsSTK) {
                                tongDG += s.donGia;
                                }
                                if(dsSTK.size() == 0)
                                    System.out.println("Chua co sach tham khao!");
                                else
                                    System.out.println("Trung binh don gia: "
                                + tongDG / dsSTK.size());
                                break;
                                case 8:
                                    for (SachGiaoKhoa s : dsSGK) {
                                    if (s.getnhaXuatBan().equalsIgnoreCase("bo giao duc")) {
                                        s.xuat();
                                        System.out.println("----------------");
                                    }
                                }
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