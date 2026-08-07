/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tiemporelax;

import java.util.Scanner;
        
/*Objetivos
 * 1. Seleccion Multiples
 *          a. Estructura
 *          b. Tipos de Condicion
 * 2. Formateo de Cadenas (printf)
 */


public class TiempoRelax {
/*
     * @Desarrollar algoritmo que me permita escoger un pais a visitar.
     * Posterior a ello, debemos nosotros escoger las posibles ciudades
     * a recorrer, sin embargo, solo se puede una ciudad.
     */
    
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        Scanner sc = new Scanner(System.in);
        
        int seleccionMenu = 0;
        char seleccionSubMenu = 0;
        

        System.out.println("Agencia de Viajes");
        System.out.printf("|%20s| |%-20s| \n", "Tanias Travel","Buen Viaje");
        System.out.println("---------------------------------------");
        System.out.println("1.Japon");
        System.out.println("1.Francia");
        System.out.println("1.Nueva Zelanda");
        System.out.println("1.Canada");
        System.out.print("");
        seleccionMenu = sc.nextInt();
        
        /*
        if/else -> Rango Valores
        switch
        */
        
        switch(seleccionMenu){
        case 1: 
        System.out.println("Nihon o yokoso");
        System.out.println("Bienvenido a JAPON");
        System.out.println("--------------------");
        System.out.println("A. Osaka");
        System.out.println("B. Tokio");
        System.out.println("C. Kioto");
        System.out.println("Respuesta: ");
        
        sc.nextLine(); //Limpieza de buffer
        seleccionSubMenu = sc.nextLine().toUpperCase().charAt(0);
        switch(seleccionSubMenu){
        
            case 'A':
                System.out.println("Super nintendo World Tour");
                break;
             case 'B':
                System.out.println("Car Meet");
                break;
            case 'C':
                System.out.println("Pabellon Dorado segun google");
                break;          
            default:
                System.out.println("Cualquier cuidad...");
                System.out.println("Porque no esta la opcion");
                System.out.println("que escogistes");
        }   
        break;    
    
        case 2: 
        System.out.println("Bienvenue a France");
        System.out.println("Bienvenido a FRANCIA");
        System.out.println("--------------------");
        System.out.println("A. Paris");
        System.out.println("B. Marsella");
        System.out.println("C. Lyon");
        System.out.println("Respuesta: ");
        
        sc.nextLine(); //Limpieza de buffer

        seleccionSubMenu = sc.nextLine().charAt(0);
        switch(seleccionSubMenu){
        
            case 'A':
                System.out.println("Torre Eiffel");
                break;
             case 'B':
                System.out.println("Palacio de Marsella");
                break;
            case 'C':
                System.out.println("El estadio!!!");
                break;          
            default:
                System.out.println("Lea ombe..no esta la opcion esa");
        break; 
        }
    
        case 3: 
        System.out.println("Nau mai, haere mai");
        System.out.println("Bienvenido a NUEVA ZELANDA");
        System.out.println("--------------------");
        System.out.println("A. Sky Tower");
        System.out.println("B. Hogbbiton");
        System.out.println("C. Mildford Sound");
        System.out.println("Respuesta: ");
        
        sc.nextLine(); //Limpieza de buffer

        seleccionSubMenu = sc.nextLine().charAt(0);
       if(seleccionSubMenu == 'A'){
                    System.out.printf("%s Sky Tower %s","\u001B[31m","\u001B[0m");
                    
                }else if(seleccionSubMenu =='B'){
                    System.out.printf("%s Hogbbiton %s","\u001B[32m","\u001B[0m");
                    
                }else if(seleccionSubMenu =='C'){
                    System.out.printf("%s Hogbbiton %s","\u001B[34m","\u001B[0m");
                }
                else{
                    System.out.println("Usted no lee va?!!!");
                }
        break; 
        }
    }
    }
    

