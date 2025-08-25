/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication1;

import java.util.Scanner;

/**
 *
 * @author Admin
 */
public class scanner{
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in); 
        System.out.print("Ingrese su nombre: ");
        String nombre = entrada.nextLine();
        
        Scanner entrada1 = new Scanner(System.in); 
        System.out.print("Ingrese su edad: ");
        int edad = entrada1.nextInt();
        
        System.out.println("El Sr. " + nombre + " tiene " + edad + " anios.");
        
    }
}
