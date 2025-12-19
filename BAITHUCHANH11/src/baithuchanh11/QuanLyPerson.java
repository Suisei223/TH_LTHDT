
package baithuchanh11;

import java.util.ArrayList;
import java.util.Scanner;

public class QuanLyPerson {
	ArrayList<Person> listds=new ArrayList<>();
	Person ps= new Person();
	
	@SuppressWarnings("resource")
	public void inputPerson()
	{
		System.out.println("Nhap ho ten: ");
		ps.setHoten(new Scanner(System.in).nextLine());
		System.out.println("Nhap dia chi: ");
		ps.setDiaChi(new Scanner(System.in).nextLine());
	}
	public Person inputStudent()
	{
		inputPerson();
		System.out.println("Nhap diem mon 1: ");
		float diem1= new Scanner(System.in).nextFloat();
		System.out.println("Nhap diem mon 2: ");
		float diem2=new Scanner(System.in).nextFloat();
		return new Student(ps.getHoten(), ps.getDiaChi(), diem1, diem2);
	}
	public Person inputEmployee()
	{
		inputPerson();
		System.out.print("Nhap he so luong: ");
                float heSoLuong = new Scanner(System.in).nextFloat();
		return new Employee(ps.getHoten(), ps.getDiaChi(), heSoLuong);
	}
	
	public Person inputCustomer()
	{
		inputPerson();
                System.out.print("Nhap ten cong ty: ");
                String tenCongTy = new Scanner(System.in).nextLine();
                System.out.print("Nhap gtri hoa don: ");
                float giaTriHoaDon = new Scanner(System.in).nextFloat();
                return new Customer(ps.getHoten(), ps.getDiaChi(), tenCongTy, giaTriHoaDon);
	}
	
	public void nhapDs()
	{
            int c;
            int chon=0;
            while(true)
            {
                System.out.println("Chon doi tuong nhap thong tin");
                System.out.println("1-Student");
                System.out.println("2-Employee");
                System.out.println("3-Customer");
                chon=new Scanner(System.in).nextInt();
                switch(chon)
                {
                case 1:
                        listds.add(inputStudent());
                        break;
                case 2:
                        listds.add(inputEmployee());
                        break;
                case 3:
                        listds.add(inputCustomer());
                        break;
                default:
                        break;
                }
                System.out.println("Muon nhap them khong?");
                System.out.println("1.Co");
                System.out.println("2.Khong");
                c=new Scanner(System.in).nextInt();
                if(c==2)
                        break;
		}
	}
	
	public void hienDs()
	{
		for(int i=0;i<listds.size();i++)
		{
			listds.get(i).hienThongTin();
		}
	}
	
	public void xoaNguoi()
	{
		System.out.println("Nhap ten nguoi can xoa: ");
		String tenNguoi=new Scanner(System.in).nextLine();
		for(int i=0;i<listds.size();i++)
		{
			if(listds.get(i).getHoten().equals(tenNguoi))
			{
				listds.get(i).hienThongTin();
				listds.remove(i);
			}
		}
	}
	
	public void sapXepTenNguoi()
	{
            for(int i=0;i<listds.size()-1;i++)
            {
                for(int j=i+1;j<listds.size();j++)
                {
                    if(listds.get(i).getHoten().compareTo(listds.get(j).getHoten())>0)
                    {
                            Person tam=new Person();
                            tam=listds.get(i);
                            listds.set(i, listds.get(j));
                            listds.set(j, tam);
                    }
                }
            }
            for (int i = 0; i < listds.size(); i++) {
                listds.get(i).hienThongTin();           
            }   
	}
}
