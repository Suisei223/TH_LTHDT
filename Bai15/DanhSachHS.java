package Bai15;

import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Scanner;



public class DanhSachHS {
	ArrayList<HocSinh> dshs = new ArrayList<>();
	public void nhapDSHS()
	{
		int n;
		System.out.println("Nhap so hoc sinh:"); n = new Scanner(System.in).nextInt();
		for(int i = 0;i<n;i++)
		{
			HocSinh hs = new HocSinh();
			hs.nhapHS();
			dshs.add(hs);
		}
		System.out.println("Da them "+n+" hoc sinh");
	}
	public void hienDSHS()
	{
		for (HocSinh hocSinh : dshs) {
			hocSinh.hienHS();
		}
	}
	public void hienHSSinhNam_GioiThieu()
	{
		System.out.println("Nhap nam sinh:");
		int nam = new Scanner(System.in).nextInt();
		System.out.println("Thong tin hoc sinh sinh nam "+nam);
		for (HocSinh hocSinh : dshs) {
			if (hocSinh.getNamSinh() == nam)
			{
				System.out.println("Ho ten:"+hocSinh.getHoTen()+",Lop: "+hocSinh.gioithieu());
				System.out.println();
			}
		}
	}
	public void ghiFileDSSV()
	{
		File f = new File("DSHS.data");
		try {
			FileOutputStream fout = new FileOutputStream(f);
			ObjectOutputStream oout = new ObjectOutputStream(fout);
			for (HocSinh hocSinh : dshs) {
				oout.writeObject(hocSinh);
			}
			oout.flush();
			oout.close();
		}catch (Exception e) {
			e.printStackTrace();
		}finally {
			System.out.println("Da ghi danh sach hoc sinh vao DSHS.data");
		}
	}
	
	public void docFileDSHS()
	{
		ArrayList<HocSinh> temp = new ArrayList<HocSinh>();
		try {
			InputStream in = new FileInputStream("DSHS.data");
			ObjectInputStream oin = new ObjectInputStream(in);
			HocSinh hs;
			while((hs = (HocSinh)oin.readObject()) != null) {
				temp.add(hs);
			}
			oin.close();
		}catch (EOFException e) {
            System.out.println("Da doc het file");
        } catch (FileNotFoundException e) {
            System.err.println("Khong tim thay file");
        } catch (IOException e) {
            System.err.println("Loi doc file");
        } catch (ClassNotFoundException e) {
            System.err.println("Loi dinh dang file");
        }
		System.out.println("Danh sach hoc sinh da doc duoc:\n");
		for (HocSinh hocSinh : temp) {
			hocSinh.hienHS();
		}
	}
	
}
