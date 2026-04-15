/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package latihan;

import java.util.Scanner;

/**
 *
 * @author HYPE AMD
 */
public class latihan1 {
    public static void main (String args[]){
       Scanner input = new Scanner(System.in); 
       
        System.out.print("Masukkan Kehadiran (%): ");
        double kehadiran = input.nextDouble();
        
        System.out.print("Masukkan Nilai Total: ");
        double N = input.nextDouble();
        
        double validasi = 21 * 75 / 100.0;
        
        char grade;
        
        if (N >= 80) {
            grade = 'A';
        } else if (N >= 70) {
            grade = 'B';
        } else if (N >= 60) {
            grade = 'C';
        } else if (N >= 55) {
            grade = 'D';
        } else {
            grade = 'E';
        }
        
        if (kehadiran >= validasi) {
            System.out.println("\n=== HASIL ===");
            System.out.println("Nilai: " + N);
            System.out.println("Grade: " + grade);
            System.out.println("Kehadiran memenuhi syarat");
        } else {
            grade = 'E'; // override grade jadi E
            System.out.println("\n=== HASIL ===");
            System.out.println("Kehadiran di bawah 75%");
            System.out.println("Nilai: " + N);
            System.out.println("Grade: " + grade);
            System.out.println("Status: Tidak Lulus");
        }
        
    }
}

