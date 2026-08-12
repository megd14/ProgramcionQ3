/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tiendasoftware;

import java.util.Scanner;

/**
 *
 * @author megd
 */
public class TiendaSoftware {

    
    
public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);

    int edad = 0;
    char operador = ' ';

    double precio = 0;
    double descuento = 0;
    double total = 0;

    System.out.println("Bienvenido ingrese su edad");
    edad = sc.nextInt();

    System.out.println("Ingrese el precio del juego");
    precio = sc.nextDouble();

    System.out.println("Tiene membresia premium? Si(S) y No(N)");
    operador = sc.next().charAt(0);

    if(edad >= 18){

        if(edad > 65 || operador == 'S'){
            descuento = 20;
        }
        else{
            descuento = 10;
        }
    }
    else{

        if(edad > 12 && operador == 'S'){
            descuento = 15;
        }
        else{
            descuento = 0;
        }
    }

    total = precio - (precio * descuento / 100);

    System.out.println("Precio original: " + precio);
    System.out.println("Descuento: " + descuento + "%");
    System.out.println("Total a pagar: " + total);
}
}