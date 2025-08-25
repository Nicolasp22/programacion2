
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Admin
 */
public class operacionesEnteros{
    public static void main(String[] args) {
        Scanner inputA = new Scanner(System.in);
        System.out.print("Ingrese el primer numero: ");
        int numero1 = inputA.nextInt();
        
        Scanner inputB = new Scanner(System.in);
        System.out.print("Ingrese el segundo numero: ");
        int numero2 = inputB.nextInt();
    
     int suma = numero1 + numero2;
     int resta = numero1 - numero2;
     int multi = numero1 * numero2;
     int division = numero1/numero2;
     
     System.out.println("Suma: " + suma);
     System.out.println("Resta: " + resta);
     System.out.println("Multiplicacion: " + multi);
     System.out.println("Division: " + division);
    }
}
