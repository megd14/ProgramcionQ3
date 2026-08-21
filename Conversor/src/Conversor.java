/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
import java.util.Scanner;

public class Conversor {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        int opcion;
        double valor, resultado;

        do {

            System.out.println("\n--- CONVERSOR DE UNIDADES ---");
            System.out.println("1. Metros a Pies");
            System.out.println("2. Kilogramos a Libras");
            System.out.println("3. Centimetros a Pulgadas");
            System.out.println("4. Salir");
            System.out.print("Elija una opcion: ");

            opcion = entrada.nextInt();

            if (opcion >= 1 && opcion <= 3) {

                System.out.print("Ingrese el valor a convertir: ");
                valor = entrada.nextDouble();

                if (valor < 0) {

                    System.out.println("Error: el valor no puede ser negativo.");

                } else {

                    switch (opcion) {

                        case 1:
                            resultado = valor * 3.28084;
                            System.out.println("Resultado: " + resultado + " pies");
                            break;

                        case 2:
                            resultado = valor * 2.20462;
                            System.out.println("Resultado: " + resultado + " libras");
                            break;

                        case 3:
                            resultado = valor / 2.54;
                            System.out.println("Resultado: " + resultado + " pulgadas");
                            break;
                    }
                }

            } else if (opcion != 4) {

                System.out.println("Opcion no valida.");

            }

        } while (opcion != 4);

        System.out.println("Programa finalizado.");
    }
}