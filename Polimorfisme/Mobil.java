/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Polimorfisme;

/**
 *
 * @author Rumah Laptop
 */
public class Mobil extends Kendaraan{
    public int jumlahPintu;
    
    public void tampilData(){
        super.tampilData();
        System.out.println("Mobil " + nama + " melaju dijalan raya dengan kecepatan " + kecepatan + " km/jam ");
        System.out.println("Mobil membuka" + jumlahPintu + "pintu.");
    }
}
