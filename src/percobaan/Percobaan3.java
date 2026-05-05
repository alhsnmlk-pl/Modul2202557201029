/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package percobaan;

import javax.swing.JOptionPane;

/**
 *
 * @author Al
 */
public class Percobaan3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here

        Percobaan3 pm3 = new Percobaan3();

        JOptionPane.showMessageDialog(null, "program menghitung luas bangun datar\n\n1. persegi panjang");
        double panjang = Double.parseDouble(JOptionPane.showInputDialog("masukkan nilai panjang:"));
        double lebar = Double.parseDouble(JOptionPane.showInputDialog("masukkan nilai lebar:"));
        double hasilPersegiP = pm3.luasPersegiP(panjang, lebar);

        JOptionPane.showMessageDialog(null, "2. segi tiga");
        double alas = Double.parseDouble(JOptionPane.showInputDialog("masukkan nilai alas:"));
        double tinggi = Double.parseDouble(JOptionPane.showInputDialog("masukkan nilai tinggi:"));
        double hasilSegiTiga = pm3.luasSegiTiga(alas, tinggi);

        JOptionPane.showMessageDialog(null, "3. lingkaran");
        double jariJari = Double.parseDouble(JOptionPane.showInputDialog("masukkan nilai jari jari:"));
        double hasilLingkaran = pm3.luasLingkaran(jariJari);

        String hasilAkhir = "====hasil perhitungan====\n"
                + "\nluas persegi panjang = " + hasilPersegiP
                + "\nluas segitiga        = " + hasilSegiTiga
                + "\nluas lingkaran       = " + String.format("%.2f", hasilLingkaran);
        JOptionPane.showMessageDialog(null, hasilAkhir);

    }

    public double luasPersegiP(double panjang, double lebar) {
        double luas = panjang * lebar;
        return luas;
    }

    double luasSegiTiga(double alas, double tinggi) {
        double luas = 0.5 * alas * tinggi;
        return luas;
    }

    double luasLingkaran(double jariJari) {
        double luas = Math.PI * jariJari * jariJari;
        return luas;
    }

}
