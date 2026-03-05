/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

/**
 *
 * @author ACER
 */
public class PegawaiTetap extends Pegawai implements Tunjangan{
    
    private int bonus;
    
    //constructor pegawaiTetap
    public PegawaiTetap(String nama, int gajiPokok) throws GajiException{
        super(nama, gajiPokok);
    }
    
    //getter
    public int getBonus(){
        return bonus;
    }    
    
    //setter
    public void setBonus(int bonus) throws GajiException{
        if (bonus < 0) {
            throw new GajiException("Bonus tidak boleh negatif");
        }
        this.bonus = bonus;
    }
    
    @Override
    public void hitungGaji() {
        int tunjangan = hitungTunjangan();
        int totalGaji = gajiPokok + tunjangan + bonus;
        System.out.println("Nama Pegawai            : " + nama);
        System.out.println("Jenis Pegawai           : Pegawai Tetap");
        System.out.println("Gaji Pokok              : " + gajiPokok);
        System.out.println("Tunjangan               : " + tunjangan);
        System.out.println("Bonus                   : " + bonus);
        System.out.println("Total Gaji              : " + totalGaji);
    }

    @Override
    public int hitungTunjangan() {
        int tunjangan = (int) (0.2 * gajiPokok);
        
        return tunjangan;
    }
}
