/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

/**
 *
 * @author ACER
 */
public class PegawaiKontrak extends Pegawai implements Tunjangan{
    
    private int lamaKontrak;
    
    //constructor pegawaiKontrak
    public PegawaiKontrak(String nama, int gajiPokok) throws GajiException{
        super(nama, gajiPokok);
    }

    //getter
    public int getLamaKontrak(){
        return lamaKontrak;
    }    
    
    //setter
    public void setLamaKontrak(int lamaKontrak) throws GajiException{
        if (lamaKontrak < 0) {
            throw new GajiException("Lama kontrak tidak boleh negatif");
        }
        this.lamaKontrak = lamaKontrak;
    }
    
    @Override
    public void hitungGaji() {
        int tunjangan = hitungTunjangan();
        int totalGaji = gajiPokok + tunjangan;
        
        System.out.println("Nama Pegawai            : " + nama);
        System.out.println("Jenis Pegawai           : Pegawai Kontrak");
        System.out.println("Gaji Pokok              : " + gajiPokok);
        System.out.println("Tunjangan               : " + tunjangan);
        System.out.println("Lama Kontrak            : " + lamaKontrak);
        System.out.println("Total Gaji              : " + totalGaji);
    }

    @Override
    public int hitungTunjangan() {
        int tunjangan = (int) (0.1 * gajiPokok);
        
        return tunjangan;
    }
}
