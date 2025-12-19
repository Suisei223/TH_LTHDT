
package bth14;

import java.util.Scanner;

public class XeDap extends PhuongTien implements Thue {
    public double giaTri;

    public XeDap(String maPhuongTien, String trangThai, String tinhTrangBaoTri, double giaTri) {
            super(maPhuongTien, trangThai, tinhTrangBaoTri);
            this.giaTri = giaTri;
    }

    public XeDap() {

    }

    public double getGiaTri() {
            return giaTri;
    }

    public void setGiaTri(double giaTri) {
            this.giaTri = giaTri;
    }
    
    public void nhapXeDap() {
        Scanner sc = new Scanner(System.in);
        super.nhapThongTin();
        System.out.printf("Nhap gia tri cua xe: ");
        giaTri = sc.nextDouble();
    }

    @Override
    public double tinhThue() {
            return 0;
    }

    @Override
    public String toString() {
        return "XeDap //MPT:" + maPhuongTien + ", TrangThai:" + trangThai + ", TinhTrangBT:"
                        + tinhTrangBaoTri + ", GT" + giaTri + ", thue:" + tinhThue() + "]";
    }

    @Override
    public void xuatThongTin() {
            System.out.println(toString());
    }
}
