
package bth14;

import java.util.Scanner;

public class PhuongTien {
    protected String maPhuongTien, trangThai, tinhTrangBaoTri;

    public PhuongTien(String maPhuongTien, String trangThai, String tinhTrangBaoTri) {
            super();
            this.maPhuongTien = maPhuongTien;
            this.trangThai = trangThai;
            this.tinhTrangBaoTri = tinhTrangBaoTri;
    }

    public PhuongTien() {
    }

    public void nhapThongTin() {
            Scanner sc = new Scanner(System.in);
            System.out.printf("Nhap ma phuong tien: ");
            maPhuongTien = sc.nextLine();
            System.out.printf("Nhap trang thai: ");
            trangThai = sc.nextLine();
            System.out.printf("Nhap tinh trang bao tri: ");
            tinhTrangBaoTri = sc.nextLine();
    }

    @Override
    public String toString() {
            return "PhuongTien [maPhuongTien=" + maPhuongTien + ", trangThai=" + trangThai + ", tinhTrangBaoTri="
                            + tinhTrangBaoTri + "]";
    }

    public void xuatThongTin() {
            System.out.println(toString());
    } 
}
