/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package hola_mundo;

/**
 *
 * @author megd
 */
public class Hola_mundo {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        System.out.println("Hola.. me llamo Marvin");
        System.out.println("Este sera mi 1er");
        System.out.println("PROGRAMA!!!!!");

        System.out.print("Vamos camino a");
        System.out.print("la clase de ");
        System.out.print("Progra!!!");
        
        System.out.println("");
        
        System.out.printf("Tu apellido es %S\n","Andrade");
        System.out.println("");
        
        System.out.printf("%S Tu apellido es\n","Andrade");
        System.out.println("");
        
        System.out.printf("Tu apellido %S es\n","Andrade");
        System.out.println("");

        System.out.println("Hola \n este es\n un nuevo\n amaneceamiento");
        System.out.println("Hola \t este es\t un nuevo\t amaneceamiento");
        
        //Variables
        int edad; //tipo entero
        double peso; //tipo decimal
        char inicial; // tipo caracter -> letra, digitos,simbolos especiales
        String nombre; // tipo cadena 
        boolean estado; //tipo estado -> true(verdadero)/ false(falso)
        
        edad = 21;
        peso = 60.5;
        inicial = 'D'; //
        nombre = "Marvin";
        
        System.out.printf("Tengo %d anios \n", edad);
        System.out.printf("Mi peso ideal es %f \n", peso);
        System.out.printf("Dime %c por mi inicial", inicial);
        System.out.printf("%s es mi nombre", nombre);

        
    }
    
}
