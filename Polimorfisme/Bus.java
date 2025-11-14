/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Polimorfisme;

/**
 *
 * @author Rumah Laptop
 */
public class Bus extends Kendaraan{
    public int kapasitas;
    
    public void tampilData(){
        super.tampilData();
         System.out.println("Bus " + nama + " melaju dijalan raya dengan membawa penumpang " + penumpang + " 50 penumpang ");
    }
}

