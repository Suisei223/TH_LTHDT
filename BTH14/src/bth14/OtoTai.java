
package bth14;

import java.util.Scanner;

public class OtoTai extends PhuongTien implements Thue {
    public double giaTri;

    public OtoTai() {
    }

    public OtoTai(String maPhuongTien, String trangThai, String tinhTrangBaoTri, double giaTri) {
            super(maPhuongTien, trangThai, tinhTrangBaoTri);
            this.giaTri = giaTri;
    }

    public double getGiaTri() {
            return giaTri;
    }

    public void setGiaTri(double giaTri) {
            this.giaTri = giaTri;
    }

    @Override
    public double tinhThue() {
            return this.giaTri * 0.1f + this.giaTri * 0.02;
    }

    public void nhapXetai() {
            Scanner sc = new Scanner(System.in);
            super.nhapThongTin();
            System.out.printf("Nhap gia tri cua xe: ");
            giaTri = sc.nextDouble();
    }

    @Override
    public String toString() {
            return "otoTai //MPT:" + maPhuongTien + ", TrangThai:" + trangThai + ", TinhTrangBT:"
                        + tinhTrangBaoTri + ", GT" + giaTri + ", thue:" + tinhThue() + "]";
    }

    @Override
    public void xuatThongTin() {
            System.out.println(toString());
    }
}
