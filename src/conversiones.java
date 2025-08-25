
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Admin
 */
public class conversiones {
    public static void main(String[] args){
        /* a */
        Scanner inputA = new Scanner(System.in);
        System.out.print("Ingrese el primer número: ");
        int numero1 = inputA.nextInt();
        
        Scanner inputB = new Scanner(System.in);
        System.out.print("Ingrese el segundo número:  ");
        int numero2 = inputB.nextInt();
        
        int division = numero1/numero2;
        System.out.println("El resultado de la division entera es: " + division);
        
        /* b */
        Scanner inputC = new Scanner(System.in);
        System.out.print("Ingrese el primer número: ");
        double numero3 = inputC.nextInt();
        
        Scanner inputD = new Scanner(System.in);
        System.out.print("Ingrese el segundo número:  ");
        double numero4 = inputD.nextInt();
        
        double division_ = numero3/numero4;
        System.out.println("El resultado de la division decimal es: "+ division_);
    }
}
