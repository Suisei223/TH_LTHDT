/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bth14;

import java.util.Scanner;

public class OtoKhach extends PhuongTien implements Thue {
    public double giaTri;
    public int viTri;

    public OtoKhach(String maPhuongTien, String trangThai, String tinhTrangBaoTri, double giaTri, int viTri) {
            super(maPhuongTien, trangThai, tinhTrangBaoTri);
            this.giaTri = giaTri;
            this.viTri = viTri;
    }

    public OtoKhach() {

    }

    public double getGiaTri() {
            return giaTri;
    }

    public int getViTri() {
            return viTri;
    }

    public void setGiaTri(double giaTri) {
            this.giaTri = giaTri;
    }

    public void setViTri(int viTri) {
            this.viTri = viTri;
    }

    public void nhapOtoKhach() {
            Scanner sc = new Scanner(System.in);
            super.nhapThongTin();
            System.out.printf("Nhap gia tri cua xe: ");
            giaTri = sc.nextDouble();
            System.out.printf("Nhap so cho ngoi: ");
            viTri = sc.nextInt();
    }

    @Override
    public double tinhThue() {
            if (viTri >= 5) {
                    return this.giaTri * 0.3f + this.giaTri * 0.1f + this.giaTri * 0.2f;
            } else {
                    return this.giaTri * 0.5f + this.giaTri * 0.1f + this.giaTri * 0.2f;
            }
    }

    @Override
    public String toString() {
            return "OtoKhach //MPT:" + maPhuongTien + ", TrangThai:" + trangThai + ", TinhTrangBT:"
                        + tinhTrangBaoTri + ", GT" + giaTri + ", thue:" + tinhThue() + "]";
    }

    @Override
    public void xuatThongTin() {
            System.out.println(toString());
    }

}

