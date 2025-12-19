/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package baithuchanh11;

public class Customer extends Person {
	private String tenCongty;
	private float giaTriHD;
	public String getTenCongty() {
		return tenCongty;
	}
	public void setTenCongty(String tenCongty) {
		this.tenCongty = tenCongty;
	}
	public float getGiaTriHD() {
		return giaTriHD;
	}
	public void setGiaTriHD(float giaTriHD) {
		this.giaTriHD = giaTriHD;
	}
	public Customer(String hoten, String diaChi, String tenCongty, float giaTriHD) {
		super(hoten, diaChi);
		this.tenCongty = tenCongty;
		this.giaTriHD = giaTriHD;
	}
	public Customer() {
	}
	
        @Override
        public void hienThongTin() {
            super.hienThongTin(); 
            System.out.println("Ten cong ty: "+this.tenCongty);
            System.out.println("Gia tri hoa don: "+this.giaTriHD);
        }
}

