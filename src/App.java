import java.util.Scanner;

import controllers.BusquedaBinaria;
import models.Persona;

public class App {
    public static void main(String[] args) throws Exception {

        Scanner teclado =new Scanner(System.in);

        System.out.println("Ingrese el numero total del listado ");

        int tam = teclado.nextInt();

        Persona[] personas = new Persona[tam];
        String nombres;
        teclado.nextLine();

        for (int i = 0; i < tam; i++) {
            System.out.println("INGRESA PERSONA ");

            System.out.println("Ingrese el nombre:");
            String nombre = teclado.nextLine();

            int edad;

            do {

                System.out.println("Ingrese la edad :");
                edad = teclado.nextInt();
                teclado.nextLine(); 

                if (edad <= 0) {


                    System.out.println(" La edad debe ser mayor que 0");
                }

            } while (edad <= 0);

            personas[i] = new Persona(nombre, edad);
        }
        System.out.println("Ingrese la edad que desea buscar"); 
        int y = teclado.nextInt();  
        teclado.close();

// Mostrar las personas y sus edades 
        System.out.println("---Personas Ingresadas----");
        for(Persona personita : personas){
            System.out.println("|" + personita + "|");
        }

        BusquedaBinaria binaria = new BusquedaBinaria();
        
        int numeroBuscar = y ;
        
        int indexResult = binaria.BusquedaBinariaEdad(personas , numeroBuscar);

        
        if(indexResult != -1){
            System.out.println( "\n" + "Se encontro la persona con la edad solicitada ");
            System.out.println( personas[indexResult] );

        }else{
            System.out.println("NO SE ENCONTRO ");
        }

    
            
    }
    

    
}
