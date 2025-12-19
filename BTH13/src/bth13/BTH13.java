/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package bth13;

import java.util.Scanner;

public class BTH13 {
    public static void menu(){
        System.out.println("=========MENU=========");
        System.out.println("1.Chuyen vien  ");
        System.out.println("2.Giang vien  ");
        System.out.println("3.Ten quan ly  ");
        System.out.println("4.Hien danh sach  ");
        System.out.println("5.Thoat.  ");
    }
    public static void main(String[] args) {
        DSNhanVien dsnv = new DSNhanVien();
        int kt=0,chon;
        do {
            menu();
            System.out.print("Chon so: ");
            chon = new Scanner(System.in).nextInt();                        
            System.out.println("======================");
            dsnv.nhapDs(chon);
            System.out.print("Co tiep tuc ko (1-co): ");
            kt = new Scanner(System.in).nextInt();
        } while (kt!=0);
    }
}
