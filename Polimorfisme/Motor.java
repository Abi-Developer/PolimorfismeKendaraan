/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Polimorfisme;

/**
 *
 * @author Rumah Laptop
 */
public class Motor extends Kendaraan{
    public String tipeMotor;
     
     public void tampilData(){
         super.tampilData();
         System.out.println("Motor" + nama + " melaju cepat di jalanan dengan kecepatan " + kecepatan + " km/jam ");
          System.out.println(tipeMotor +"Motor melakukan wheelie!");
     }
}
