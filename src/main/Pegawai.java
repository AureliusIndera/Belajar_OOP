/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

/**
 *
 * @author ACER
 */
public abstract class Pegawai {
    //constructor
    protected String nama;
    protected int gajiPokok;
    
    public Pegawai(String nama, int gajiPokok) throws GajiException{
        if(gajiPokok < 0){
            throw new GajiException("Gaji pokok tidak boleh negatif");
        }
        this.nama = nama;
        this.gajiPokok = gajiPokok;
    }
    
    public String getNama(){
        return nama;
    }
    
    public void setNama(String nama) {
        this.nama = nama;
    }
   
    public int getGajiPokok(){
        return gajiPokok;
    }
    
    public void setGajiPokok(int gajiPokok) throws GajiException{
        if(gajiPokok < 0){
            throw new GajiException("Gaji pokok tidak boleh negatif");
        }
        this.gajiPokok = gajiPokok;
    }
    
    //method
    public abstract void hitungGaji();
    
    
}
