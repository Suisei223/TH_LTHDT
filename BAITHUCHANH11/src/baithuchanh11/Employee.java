/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package baithuchanh11;
 
public class Employee extends Person {
	private float hsl;
	final float Lcb=1000000;
	public float getHsl() {
		return hsl;
	}
	public void setHsl(float hsl) {
		this.hsl = hsl;
	}
	public float getLcb() {
		return Lcb;
	}
	public Employee(String hoten, String diaChi, float hsl) {
		super(hoten, diaChi);
		this.hsl = hsl;
	}
	public Employee() {
		
	}
	
	public float tinhLuong()
	{
		return Lcb*this.hsl;
	}
	
   
        @Override
        public void hienThongTin() {
        super.hienThongTin();
        System.out.println("He so luong: "+this.hsl);
        System.out.println("Tinh luong: "+ tinhLuong());
    }
}
