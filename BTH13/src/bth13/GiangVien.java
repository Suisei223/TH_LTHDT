
package bth13;

import java.util.Scanner;

public class GiangVien extends CanBo implements Luong {
    
    public String khoa;

    @Override
    public float TinhLuong() {
        return this.hsl * 1350000 + this.hsl * 1350000 * 0.2f;
    }

    @Override
    public void nhap() {
        super.nhap(); 
        System.out.print("Nhap khoa: ");
        this.khoa = new Scanner(System.in).nextLine();
    }

    @Override
    public void xuat() {
        super.xuat(); 
        System.out.println("Khoa:" + this.khoa);
        System.out.println("Luong: " + TinhLuong());
    }   
}
