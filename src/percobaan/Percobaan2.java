/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package percobaan;
import java.util.Scanner;

/**
 *
 * @author Al
 */
public class Percobaan2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Percobaan2 p2 = new Percobaan2();
        

        System.out.println("program menghitung volume bangun lingkaran\n1. tabung, 2. kerucut, 3.bola");
        
        Scanner input = new Scanner(System.in);
        
        System.out.print("masukkan nilai diameter: ");
        double diameter = input.nextDouble();

        System.out.print("masukkan nilai tinggi : ");
        double tinggi = input.nextDouble();

        double hasilLuasLingkaran = p2.luas_lingkaran(diameter);
        double hasilTabung = p2.volume_tabung(diameter, tinggi);
        double hasilKerucut = p2.volume_kerucut(diameter, tinggi);
        double hasilBola = p2.volume_bola(diameter);

        System.out.println("====hasil perhitungan====");
        System.out.println("luas lingkaran   = " + String.format("%.2f", hasilLuasLingkaran));
        System.out.println("volume tabung    = " + String.format("%.2f", hasilTabung));
        System.out.println("volume kerucut   = " + String.format("%.2f", hasilKerucut));
        System.out.println("volume bola      = " + String.format("%.2f", hasilBola));

    }

    double luas_lingkaran(double diameter) {
        double jari2 = diameter / 2;
        double luas = Math.PI * Math.pow(jari2, 2);
        return luas;
    }

    double volume_tabung(double diameter, double tinggi) {
        double luas = luas_lingkaran(diameter);
        double volume = luas * tinggi;
        return volume;
    }

    double volume_kerucut(double diameter, double tinggi) {
        double luas = luas_lingkaran(diameter);
        double volume = (1.0 / 3.0) * luas * tinggi;
        return volume;
    }

    double volume_bola(double diameter) {
        double jari2 = diameter / 2;
        double volume = (4.0 / 3.0) * Math.PI * Math.pow(jari2, 3);
        return volume;
    }
}
