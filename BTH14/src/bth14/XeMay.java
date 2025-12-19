
package bth14;

import java.util.Scanner;

public class XeMay extends PhuongTien implements Thue{
    public double giaTri;

    public XeMay(String maPhuongTien, String trangThai, String tinhTrangBaoTri, double giaTri) {
            super(maPhuongTien, trangThai, tinhTrangBaoTri);
            this.giaTri = giaTri;
    }

    public XeMay() {

    }

    public double getGiaTri() {
            return giaTri;
    }

    public void setGiaTri(double giaTri) {
            this.giaTri = giaTri;
    }

    @Override
    public double tinhThue() {
            return this.giaTri * 0.2f + this.giaTri * 0.05f;
    }

    public void nhapXeMay() {
            Scanner sc = new Scanner(System.in);
            super.nhapThongTin();
            System.out.printf("Nhập giá trị của xe: ");
            giaTri = sc.nextDouble();
    }

    @Override
    public String toString() {
            return "XeMay //MPT:" + maPhuongTien + ", TrangThai:" + trangThai + ", TinhTrangBT:"
                        + tinhTrangBaoTri + ", GT" + giaTri + ", thue:" + tinhThue() + "]";
    }

    @Override
    public void xuatThongTin() {
            System.out.println(toString());
    }
}
