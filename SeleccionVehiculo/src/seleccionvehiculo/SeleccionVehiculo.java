/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package seleccionvehiculo;

import java.util.Scanner;

/*
* Objetivo
* Estructura o Formato
*      a. Palabaras
*      b.Bloques
*      c.Condiciones
* 2.Tipos de Seleccion
*     a.Simple
*     b.Doble
*
* 3.Condiciones
*     a.Tipos de Condiciones
*     b.Tipos de Comparacion
*/

public class SeleccionVehiculo {

/*
    Desarrollar  un algoritmo que me permita determinar los siguientes elementos de un vehiculo:
    a. Si el tamanio del tanque de combustible agarra mas de 30 litros
                                                             (Dato numerico)
    b. El tipo de combutible si es o no Diesel               (Dato tipo caracter)
    c. Si energeticamente eficiente y ecologico              (Dato de Cadena)
 */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner entrada = new Scanner(System.in);
        int cantidadLitros = 0;
        char respuestaTipo = 'a';
        String respuestaCadena = "John Doe";
        
        System.out.println("Me dijeron que eras duenio de un vehiculo verde \"Verde\"");
        System.out.println("Tienes que echarle biodiesel");
        System.out.print("Cuantos litros agarra?");
        cantidadLitros = entrada.nextInt();
        
        if(cantidadLitros>=30){
            System.out.println("Es un vehiculo con");
            System.out.println("grandes capacidades");
            System.out.println("Seguro la factura es alta!!!");
        }
        System.out.println("");
        
        System.out.println("Tu vehiculo es Diesel Verde? (x = si , y = no)");
        respuestaTipo = entrada.nextLine().charAt(0);
        
        if(respuestaTipo == 'x'){
            System.out.println("Si es Diesel verde!!");
            System.out.println("Diesel combinado con ethanol");
            System.out.println("Se saca del maiz");
        }
        else
        {
            System.out.println("Uyyy...eres anticlimatico");
            System.out.println("Calentamiento Global!!!");
        }
        
        System.out.println("");
        /*
        System.out.println("Tu carro es energeticamente eficiente?");
        respuestaCadena = entrada.nextLine();*/
        
        if(respuestaCadena.equals("si")){
            System.out.println("Excelente");
            System.out.println("Amigable con el medio ambiente");
        }
        else
        {
            System.out.println("Uyy...busca que se puede hacer");
        }
        
        
        
    }
    
}
