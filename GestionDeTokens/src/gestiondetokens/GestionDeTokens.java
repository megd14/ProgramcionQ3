/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package gestiondetokens;

import java.util.Random;
import java.util.Scanner;


/*
* Objetivos 
 * 1. Utilizar el ciclo de repeticion DO - WHILE
 * 2. Uso de Nuevas Librerias
 *      a. Random
 * 3. Uso de Otras Funciones de String
*/

/* Desarrollar un algoritmo que me permita registrar
     * un dispositivo y generar un token para su sesion
     * de validacion mientras se esta navegando con dicho dispositivo.
     * 
     * Contexto del problema:
       Un sistema de gestión de red necesita registrar 
      nuevos enrutadores (routers) y asignarles una clave 
        de sesión única generada aleatoriamente. 
        
       Sin embargo, el canal de comunicación tiene "ruido",
       por lo que la generación de la clave no siempre 
       es constante.
     */
public class GestionDeTokens {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
      
        Scanner sc = new Scanner(System.in);
        Random RD = new Random();
        
        boolean longitudCorrecta = true;
        boolean prefijoCorrecto = true;
        boolean validacionCorrecta = true;
        int tipocaracter = 0;
        int numerotoken = 0;
        char letratoken = 'a';
        String token  = "s";
        
        String nombreEquipo = "a";
       
        do{
        System.out.println("Ingrese el nombre de su equipo");
        nombreEquipo = sc.nextLine().toUpperCase();
        
        System.out.printf("\nNombre del equipo: %\n", nombreEquipo);
        
        longitudCorrecta = nombreEquipo.length() == 8;//recorre y cuenta el tamano o cantidad de caracter que esta almacenada en esta variable nombreEquipo
        prefijoCorrecto = nombreEquipo.startsWith("RT")||nombreEquipo.startsWith("SW");//va evaluar si comienza RT
                
        //System.out.println(longitudCorrecta);
        //System.out.println(prefijoCorrecto);
        validacionCorrecta = longitudCorrecta && prefijoCorrecto;
        }
        while(!validacionCorrecta);
        System.out.println("Registro Coreecto");
        
        while(token.length()<12){
        
            tipocaracter = RD.nextInt(2);
            
            if(tipocaracter == 0){
            numerotoken = RD.nextInt(10);
            token = token + numerotoken;
            }//end if
            else{
            letratoken = (char)(RD.nextInt(26)+65);//(char) casting = conversion temporal de entero a double
            token = token + letratoken;  
            }
        
            System.out.printf("Tokem es: % s");   
        }  
        
    }   
    }
    

