
package baithuchanh11;

public class Person {
    private String hoten;
    private String diaChi;
	
	
    public String getHoten() {
		return hoten;
	}


    public void setHoten(String hoten) {
		this.hoten = hoten;
	}


    public String getDiaChi() {
		return diaChi;
	}


    public void setDiaChi(String diaChi) {
		this.diaChi = diaChi;
	}


    public Person(String hoten, String diaChi) {
		super();
		this.hoten = hoten;
		this.diaChi = diaChi;
	}


    public Person() {
		super();
	}
	
    public void hienThongTin(){
	        
	        System.out.println("Ho ten: " + this.hoten);
	        System.out.println("Dia chi: " + this.diaChi);
	  }
	
}
