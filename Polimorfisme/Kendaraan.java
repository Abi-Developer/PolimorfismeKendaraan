/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Polimorfisme;

/**
 *
 * @author Rumah Laptop
 */
public class Kendaraan {
    public String nama;
    public int kecepatan;
    public int penumpang;
    
    public void tampilData(){
        System.out.println("Kenddaraan sedan berjala.....");
        System.out.println("=============================");
        System.out.println("Nama Kendaraan : " +nama);
        System.out.println("Melaju di kecepatan : " +kecepatan);
        System.out.println("Berpenumpang : " +penumpang);
    }
}
