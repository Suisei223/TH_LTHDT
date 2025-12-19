
package baithuchanh9;

import java.util.Scanner;

public class CONGNHAN {
    static float lcb=1150;
	private float hsl;
	private String hoTen;
	private float pc;

    public CONGNHAN(float hsl, String hoTen, float pc) {
        this.hsl = hsl;
        this.hoTen = hoTen;
        this.pc = pc;
    }
	
        public float getHsl() {
		return hsl;
	}
	public void setHsl(float hsl) {
		this.hsl = hsl;
	}
	public String getHoTen() {
		return hoTen;
	}
	public void setHoTen(String hoTen) {
		this.hoTen = hoTen;
	}
	public float tinhLuong() {
		return lcb*hsl;
	}
	
	public float tinhLuongCoPC() {
		return lcb*hsl*(1+pc);
	}

	public float tongTienChenhLech() {
		float tongTienChenh= tinhLuongCoPC()-tinhLuong();
		System.out.println("\nTong tien chenh lech do chi phi tra phu cap:"+tongTienChenh);
                return tongTienChenh;
	}
	public void nhap() {
		Scanner sc= new Scanner(System.in);
		System.out.println("Nhap ho ten: ");
		hoTen=sc.nextLine();
		System.out.println("Nhap hsl: ");
		hsl=sc.nextFloat();
		System.out.println("Nhap muc phu cap P:");
		pc=sc.nextFloat();
	}
	
	public void hien() {
		System.out.printf("\nHo ten:%s",hoTen);
		System.out.printf("   HSL:%5.4f",hsl);
		System.out.printf("   Luong:%10.0f",tinhLuong());
		System.out.printf("  Luong co phu cap:%10.0f",tinhLuongCoPC());
		//System.out.printf("  Tong tien chenh lech:%f",tongTienChenhLech());
	}
}
