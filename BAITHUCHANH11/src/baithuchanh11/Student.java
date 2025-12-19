
package baithuchanh11;

public class Student extends Person {
	private float diemMon1;
	private float diemMon2;
	public float getDiemMon1() {
		return diemMon1;
	}
	public void setDiemMon1(float diemMon1) {
		this.diemMon1 = diemMon1;
	}
	public float getDiemMon2() {
		return diemMon2;
	}
	public void setDiemMon2(float diemMon2) {
		this.diemMon2 = diemMon2;
	}
	public float diemTB()
	{
		return (this.diemMon1+this.diemMon2)/2;
	}
	public Student(String hoten, String diaChi, float diemMon1, float diemMon2) {
		super(hoten, diaChi);
		this.diemMon1 = diemMon1;
		this.diemMon2 = diemMon2;
	}
	public Student() {
		
	}
	
        @Override
	public void hienThongTin() {
	        super.hienThongTin();    
	        System.out.println("Diem mon 1 = "+ this.diemMon1);
	        System.out.println("Diem mon 2 = "+ this.diemMon2);
	        System.out.println("Diem TB = "+ diemTB());      
	    }
}

