package Bai15;

import java.util.Scanner;

public class MainClass {
	public static void main(String[] args) {
		int chon;
		DanhSachHS ds = new DanhSachHS();
		do {
			System.out.println("1.Nhap hoc sinh.");
			System.out.println("2.Hien danh sach hoc sinh.");
			System.out.println("3.Hien ten hoc sinh co nam sinh ,lop. ");
			System.out.println("4.Luu file.");
			System.out.println("5.Doc file.");
			System.out.println("0.Thoat.");
			System.out.println("Lua chon:");
			chon = Integer.parseInt(new Scanner(System.in).nextLine());
			switch(chon) {
			case 1:
				ds.nhapDSHS();
				break;
			case 2:
				ds.hienDSHS();
				break;
			case 3:
				ds.hienHSSinhNam_GioiThieu();
				break;
			case 4:
				ds.ghiFileDSSV();
				break;
			case 5:
				ds.docFileDSHS();
				break;
			case 0:
				System.out.println("Thoat");
				break;
			}
		}while(chon!= 0);
	}
}
