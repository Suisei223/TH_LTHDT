
package baithuchanh9;

import java.util.Scanner;

public class DSCONGNHAN {
    CONGNHAN ds[];
    int n;
        
    public void nhapDS() {
        Scanner sc = new Scanner(System.in);
        do {
                System.out.println("Nhap so luong cong nhan: ");
                n = sc.nextInt();
        } while (n <= 0 || n >= 20);
        ds = new CONGNHAN[n];
        for (int i = 0; i < n; i++) {
                ds[i] = new CONGNHAN();
                ds[i].nhap();
        }
    }

    public void hienDS() {
            System.out.println("\nDanh sach cong nhan :");
            for (int i = 0; i < n; i++) {
                    ds[i].hien();
            }
    }

    public void CNCoLuongLonHonS() {
            float S;
            Scanner sc = new Scanner(System.in);
            System.out.println("\nNhap S:");
            S = sc.nextFloat();
            System.out.println("\nDanh sach ho ten cong nhan co luong lon hon S la:");
            for (int i = 0; i < n; i++) {
                    if (ds[i].tinhLuong() > S) {
                            System.out.println(ds[i].getHoTen());
                    }
            }
    }
    public void tongTienCL(){
        double sum =0;
        for ( int i =0; i<n; i++){
            sum = (ds[i].tinhLuongCoPC() - ds[i].tinhLuong());
        }
        System.out.print("\n Tong so tien chenh lech la:"+sum);
    }
}
