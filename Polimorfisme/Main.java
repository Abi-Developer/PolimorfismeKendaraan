/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Polimorfisme;

/**
 *
 * @author Rumah Laptop
 */
public class Main {
    
    public static void main(String args[]){
        Kendaraan k = new Kendaraan();
        Mobil m = new Mobil();
        Motor mt = new Motor();
        Bus b = new Bus();
        k = m;
        k.tampilData();
        
        m.jumlahPintu = 4;
        m.kecepatan = 40;
        m.nama = "Fortuner";
        m.penumpang = 4;
        
        mt.tipeMotor = "Bebek";
        mt.kecepatan = 40;
        mt.nama = "Supra X";
        mt.penumpang = 2;
        
        b.kecepatan = 50;
        b.kapasitas = 36;
        b.nama = "Al-Fayed";
        b.penumpang = 20;
        
        Kendaraan[] arrK = new Kendaraan[3];
        arrK[0] = m;
        arrK[1] = mt;
        arrK[2] = b;
        
        System.out.println("================================");
        arrK[0].tampilData();
        System.out.println("--------------------------------");
        arrK[1].tampilData();
        System.out.println("--------------------------------");
        arrK[2].tampilData();
        System.out.println("================================");
        
        jenisKendaraan(m);
        jenisKendaraan(mt);
        jenisKendaraan(b);
    }
    
    public static void jenisKendaraan(Kendaraan K) {
        if (K instanceof Mobil) {
            Mobil M = (Mobil)K;
            String jenisK = M.nama;
            System.out.println("Jenis kendaraan ini adalah : "+jenisK);
        }else if (K instanceof Motor) {
            Motor MT = (Motor)K;
            String jenisK = MT.nama;
            System.out.println("Jenis kendaraan ini adalah : "+jenisK);
        }else if (K instanceof Bus) {
            Bus B = (Bus)K;
            String jenisK = B.nama;
            System.out.println("Jenis kendaraan ini adalah : "+jenisK);
        }
        
        System.out.println("-------------------------");
    }
}
