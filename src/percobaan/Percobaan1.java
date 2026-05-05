/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package percobaan;

/**
 *
 * @author Al
 */
public class Percobaan1 {
    public static void main(String args[]) {
        
        int bil = 10;
        String b[] = {"a", "b", "c"};

        
        try {
            System.out.println(bil / 0);
        } catch (ArithmeticException ai) {
            System.out.println("Error Aritmetik");
            System.out.println(ai.getMessage());
        }

        
        try {
            System.out.println(b[3]);
        } catch (ArrayIndexOutOfBoundsException n) {
            System.out.println("Error karena melebihi kapasitas array");
            System.out.println(n.getMessage());
        } catch (Exception e) {
            System.out.println("Ada error");
            System.out.println(e.getMessage());
        }
        
        
    }
}
