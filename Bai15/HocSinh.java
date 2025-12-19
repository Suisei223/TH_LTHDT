package Bai15;

import java.io.Serializable;
import java.util.Scanner;

public class HocSinh extends Nguoi implements Serializable,IHoatdong{
	private String tenLop;
	public String gioithieu()
	{
		return this.tenLop;
	}
	
	public HocSinh() {
	}

	public HocSinh(String hoTen, int namSinh, boolean gioiTinh, String tenLop) {
		super(hoTen, namSinh, gioiTinh);
		this.tenLop = tenLop;
	}
	public void nhapHS()
	{
		super.nhap();
		Scanner sc = new Scanner(System.in);
		System.out.println("Nhap ten lop:");this.tenLop =sc.nextLine();
		System.out.println();
	}
	public void hienHS()
	{
		super.hien();
		System.out.println("Lop:"+tenLop);
		System.out.println();
	}
	
}
