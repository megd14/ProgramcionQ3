/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package conversiones;


import java.util.Scanner; 

/**
 *
 * @author megd
 */
public class Conversiones {
    public static void main(String[] args) {
        // TODO code application logic here        
        //declarar variables
        int pulgadas = 0;
        double resultadoCM = 0;
        double kilometros = 0;
        double millas = 0;
        double farenheit = 0;
        double celsius = 0;
        
        pulgadas = 10; //los datos van a ser de DER a IZQ -> =
        resultadoCM = pulgadas * 2.54; 
        System.out.printf("%d pulgadas es igual a %.2f cm", pulgadas,resultadoCM);
        
        Scanner teclado = new Scanner(System.in);
        
        System.out.println("");
        System.out.println("-----Cuantos kilometros hay en un TGU-SPS-----");
        kilometros = teclado.nextDouble();
        millas = kilometros/1.6;
        System.out.printf("%.2f km es igual a %.2f millas",kilometros,millas);
        System.out.println("");
        System.out.println("");
              
        
        System. out.println("-----Ingrese la temperatura en farenheit-----");
        farenheit = teclado.nextDouble();
        celsius = (farenheit -32) * 5/9;
        System.out.printf("%.2f Farenheit equivale a %.2f grados celsius", farenheit, celsius);
        System.out.println("");
        
        
        
    }//fin del main
    
}//fin class conversiones
