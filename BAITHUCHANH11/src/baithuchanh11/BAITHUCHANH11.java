
package baithuchanh11;

import java.util.Scanner;

public class BAITHUCHANH11 {

    public static void main(String[] args) {
        QuanLyPerson qlP= new QuanLyPerson();
        int chon=0;
        do
        {
            System.out.println("_________________MENU______________");
            System.out.println("1.Nhap");
            System.out.println("2.Hien");
            System.out.println("3.Xoa");
            System.out.println("4.Sap xep");
            System.out.println("5.Thoat");
            System.out.println("moi chon:");
            chon=new Scanner(System.in).nextInt();
            switch(chon)
            {
            case 1:
                    qlP.nhapDs();
                    break;
            case 2:
                    qlP.hienDs();
                    break;
            case 3:
                    qlP.xoaNguoi();
                    break;
            case 4:
                    qlP.sapXepTenNguoi();
                    break;
            case 5:
                    System.exit(0);
                    break;
            default:
                    break;
                }
        }while(chon!=5);
	}
    }
    

