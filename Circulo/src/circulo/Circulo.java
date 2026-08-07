/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package circulo;

import java.util.Scanner;

/*
 * Ejercicio 2: Uso de la librería Math.
 * Calcula el área y la circunferencia de un círculo.
 *
 * @author Marvin Gamoneda
 */
public class Circulo {
 public static void main(String[] args) {
     
 Scanner sc = new Scanner(System.in);
 
 // Pido el radio
 System.out.print("Ingrese el radio del circulo: ");
 double radio = sc.nextDouble();
 
 // Área = PI * radio^2
 double area = Math.PI * Math.pow(radio, 2);
 
 // Circunferencia = 2 * PI * radio
 double circunferencia = 2 * Math.PI * radio;
 
     System.out.println(""); //Espaciado
 System.out.println("El area del circulo es: " + area);
 System.out.println("La circunferencia del circulo es: " + circunferencia);
 }
}
 
