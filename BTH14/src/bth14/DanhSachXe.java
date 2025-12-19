
package bth14;

import java.util.ArrayList;
import java.util.Scanner;

public class DanhSachXe {
    ArrayList<PhuongTien> listPhuongTien = new ArrayList<>();

    public void nhapDs() {
        Scanner sc = new Scanner(System.in);
        int option, soLuong;
        System.out.println("-------- Chon doi tuong thuc hien --------");
        System.out.println("1. Xe dap");
        System.out.println("2. Xe may");
        System.out.println("3. Xe khach");
        System.out.println("3. Xe tai");
        System.out.println("0. Thoat");
        System.out.print("Moi chon: ");
        option = sc.nextInt();
        sc.nextLine();
        switch (option) {
        case 3:
                System.out.printf("Nhap so luong xe khach: ");
                soLuong = sc.nextInt();
                for (int i = 0; i < soLuong; i++) {
                        OtoKhach xk = new OtoKhach();
                        xk.nhapOtoKhach();
                        listPhuongTien.add(xk);
                }
                break;
        case 1:
                System.out.printf("Nhap so luong xe dap: ");
                soLuong = sc.nextInt();
                for (int i = 0; i < soLuong; i++) {
                        XeDap xd = new XeDap();
                        xd.nhapXeDap();
                        listPhuongTien.add(xd);
                }
                break;
        case 2:
                System.out.printf("Nhập số lượng xe máy: ");
                soLuong = sc.nextInt();
                for (int i = 0; i < soLuong; i++) {
                        XeMay xm = new XeMay();
                        xm.nhapXeMay();
                        listPhuongTien.add(xm);
                }
                break;
        case 4:
                System.out.printf("Nhap so luong xe tai: ");
                soLuong = sc.nextInt();
                for (int i = 0; i < soLuong; i++) {
                        OtoTai xt = new OtoTai();
                        xt.nhapXetai();
                        listPhuongTien.add(xt);
                }
                break;
        default:
                throw new IllegalArgumentException("Unexpected value: " + option);
        }
    }

    public void xuatDs() {
        for (int i = 0; i < listPhuongTien.size(); i++) {
                listPhuongTien.get(i).xuatThongTin();
        }
    }

}
