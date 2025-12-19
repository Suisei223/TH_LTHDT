package bai17;

import java.util.Scanner;

public class test {
public static void main(String[] args) {
 DSquanliTour dst= new DSquanliTour();
 Scanner sc = new Scanner(System.in);
 int lc = 0;
 do {
  System.out.println("nhap lua chon :");
  System.out.println("---menu---");
  System.out.println("1.nhap them tour vao ds \n"
    + "2.ghi ds tour vao file tour.dat \n"
    + "3.doc file tour.dat \n"
    + "4.them khach hang vao ds \n"
    + "5.luu ds khach hang vao file kh.dat \n"
    + "6.doc file kh.dat \n"
    + "7.nhap bang dat tour cho  khach hang co trong file kh.dat \n"
    + "8.luu vao file dattour.dat \n"
    + "9.doc file dattour.dat \n");
  lc = sc .nextInt();
  sc.nextLine();
  switch (lc) {
  case 1:
   System.out.println("nhap ma tour :");int maTour = sc.nextInt();
   sc.nextLine();
   System.out.println("nhap kieu tour :");String kieuTour = sc.nextLine();
   System.out.println("thong tin tour :");String thontinT = sc.nextLine();
   System.out.println("nhap don gia :");float dongia = sc.nextFloat();
   Tour t = new Tour(maTour, kieuTour, thontinT, dongia);
   dst.themtour(t);
   dst.indstour();
   break;
  case 2 :
   dst.ghifileTour();
   System.out.println("da ghi file vao tour.dat");
   break;
  case 3 :
   dst.docfileTour();
   //dst.indstour();
   break;
  case 4 :
   System.out.println("nhap ma khach hang :");int maKH = sc.nextInt();
   sc.nextLine();
   System.out.println("nhap ten khach hang :");String tenKH = sc.nextLine();
   System.out.println("nhap kieu khach hang :");String kieuKH = sc.nextLine();
   khachHang kh = new khachHang(maKH, tenKH, kieuKH);
   dst.themKH(kh);
   dst.indskhachhang();
   break;
  case 5:
   dst.ghifileKH();
   System.out.println("da ghi file kh");
   break;
  case 6:
   dst.docfileKH();
   dst.indskhachhang();
   break;
  case 7:
   System.out.println("nhap ma kh :");int makh = sc.nextInt();
   System.out.println("nhap ten kh :");String tenkh = sc.nextLine();
   System.out.println("nhap kieu kh :");String kieuKH1 = sc.nextLine();
   System.out.println("nhap so nguoi dang ki :");int songuoi = sc.nextInt();
   System.out.println("nhap ngay bat dau :");int ngaybd= sc.nextInt();
   BangDatTour dt = new BangDatTour(makh, tenkh, kieuKH1, songuoi, ngaybd);
   dst.indstour();
   break;
  case 8:
   dst.ghifileDatTour();
   System.out.println("da luu file ");
   break;
  case 9 :
   dst.docfileKH();
   dst.docfileDatTour();
   break;
  default:
   break;
  }
 }
 while (lc != 0);
}
}