/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package main;
import java.util.Scanner;

/**
 *
 * @author ACER
 */
public class Main {

    public static void main(String[] args) {
        
        try {
            Scanner input = new Scanner(System.in);
            System.out.println("Masukkan Jumlah Pegawai : ");
            int banyakPegawai = input.nextInt();
            input.nextLine();
            Pegawai[] daftarPegawai = new Pegawai[banyakPegawai];
            
            for (int i = 0; i < banyakPegawai;i++) {
                System.out.println("Pegawai ke-" + (i+1));
                System.out.println("Masukkan Nama           : ");
                String nama = input.nextLine();
                System.out.println("Masukkan Gaji           : ");
                
                int gajiPokok = input.nextInt();
                input.nextLine();
                
                System.out.println("Pilih Jenis Pegawai      ");
                System.out.println("1. Pegawai Tetap");
                System.out.println("2. Pegawai Kontrak");
                System.out.println("Masukkan Jenis Pegawai  : ");
                
                int pilihan = input.nextInt();
                input.nextLine();
                
                switch (pilihan){
                    case 1 : {
                        PegawaiTetap p = new PegawaiTetap(nama,gajiPokok);
                        System.out.println("Masukkan Bonus          : ");
                        
                        int bonus = input.nextInt();
                        input.nextLine();
                        p.setBonus(bonus);
                        daftarPegawai[i] = p;
                        break;
                        
                    } case 2 : {
                        PegawaiKontrak p = new PegawaiKontrak(nama,gajiPokok);
                        System.out.println("Masukkan Lama Kontrak   : ");
                         
                        int lamaKontrak = input.nextInt();
                        input.nextLine();
                        p.setLamaKontrak(lamaKontrak);
                        daftarPegawai[i] = p;
                        break;
                        
                    } default : {
                            System.out.println("Pilihan tidak valid");
                            i--;
                    }
                }
                System.out.println("");
            }
            
             for(Pegawai p : daftarPegawai){
                 p.hitungGaji();
                 System.out.println();
             } 
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
    
}
