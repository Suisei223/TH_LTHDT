package Bai15;

import java.io.Serializable;
import java.util.Scanner;

public class Nguoi implements Serializable {
	protected String hoTen;
	protected int namSinh;
	protected boolean gioiTinh;
	public Nguoi() {
	}
	public Nguoi(String hoTen, int namSinh, boolean gioiTinh) {
		this.hoTen = hoTen;
		this.namSinh = namSinh;
		this.gioiTinh = gioiTinh;
	}
	public String getHoTen() {
		return hoTen;
	}
	public void setHoTen(String hoTen) {
		this.hoTen = hoTen;
	}
	public int getNamSinh() {
		return namSinh;
	}
	public void setNamSinh(int namSinh) {
		this.namSinh = namSinh;
	}
	public boolean isGioiTinh() {
		return gioiTinh;
	}
	public void setGioiTinh(boolean gioiTinh) {
		this.gioiTinh = gioiTinh;
	}
	public void nhap()
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Nhap ho ten:");this.hoTen = sc.nextLine();
		System.out.println("Nhap nam sinh:");this.namSinh = Integer.parseInt(sc.nextLine());
		System.out.println("Nhap gioi tinh(nam|nu):"); this.gioiTinh = (sc.nextLine().compareTo("nam")==0);
	}
	public void hien()
	{
		System.out.println("Ho ten:"+hoTen);
		System.out.println("Nam sinh:"+namSinh);
		String gt = (this.gioiTinh == true?"nam":"nu");
		System.out.println("Gioi tinh:"+gt);
		
	}
	
}
