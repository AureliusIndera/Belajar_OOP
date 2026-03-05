/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

/**
 *
 * @author ACER
 */
public class GajiException extends Exception{
    public GajiException(){
        super();
    }
   
    public GajiException(String message){
        super(message);
    }
    
    public GajiException(Throwable cause){
        super(cause);
    }
    
}
