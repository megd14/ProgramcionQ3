/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package donaciondesangre;

import java.util.Scanner;

/**
 *
 * @author megd
 */
public class DonacionDeSangre {
/*
     * Desarrollar un algoritmo que permita determinar si
     * el usuario puede donar sangre o no, basandose en su edad (18 - 65)
     * y peso (Mas de 110 lbs). 
     * Si se llega a cumplir los criterios antes expuestos, solo
     * se podra donar sangre si ha comido.
     * 
     * Otro elemento que se tiene que considerar para poder donar sangre
     * es tener el nivel de hierro/hemoglobina en la sangre en los 
     * niveles adecuados.
     * Para los hombres tiene que ser mas de 14 y las mujeres mas de 12
     * 
     */
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        //AND && (Y)
        /*
                Dinero      Tiempo      Resultado
                Si(V)       Si(V)       
                Si(V)       No(F)
                No(F)       Si(V)
                No(F)       No(F)
        */
        Scanner entrada = new Scanner(System.in);

        int edad = 0;
        int peso = 0;
        double pesolibras = 0;
        boolean desayuno = true;
        char comio = 's'; 
        int niveles = 0;
        String genero = "x";
        
        //Print en pantalla
        System. out.println ("Bienvendido a la Cruz Roja");
        System. out.println("Sistema de control de donación de sangre");
        System. out.println("Por favor, acontinuación ingresa tu edad");
        edad = entrada.nextInt ();
        entrada.nextLine(); //Limpiar el Buffer De Numerico a Caracter es necesrio limpiar el Buffe
        System. out.println("Ingrese su peso");
        pesolibras = entrada.nextDouble();

        if(edad>=18 && edad<=65 && pesolibras>=110){
            entrada.nextLine();
            
            System.out.println("Ya comio?");
            comio = entrada.nextLine().charAt(0);
            
            if(comio == 'S' || comio == 's')
            System.out.println("Si puede donar");
            else{
                System.out.println("Necesita comer");
            }
        }
        else{
            System.out.println("No se puede donar");
        }

        
        System.out.println("Cuales son sus niveles de hierro?");
        niveles = entrada.nextInt();
       
        System.out.println("Eres Hombre o Mujer?");
        genero = entrada.nextLine().toUpperCase();
        
        if ((niveles>=14 && genero.equals("Hombre")) || ((niveles >=12 && genero.equals("Mujer")))){
            System.out.println("Si se puede donar sangre");
        }
        else{
            System.out.println("No se puede donar sangre.");
        }
     
        
    }  
}
