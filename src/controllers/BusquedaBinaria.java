package controllers;

import models.Persona;

public class BusquedaBinaria{
    public void  imprimir(Persona[] personas){
        System.out.println("EDADES ORDENADAS");
        for(int i = 0 ; i <  personas.length; i++){
            System.out.print("|" + personas[i].getEdad() + " | ");
            System.out.print("");
            
        }
        System.out.println();
        System.out.println();
    }



    public int BusquedaBinariaEdad(Persona[] personas , int clave){
        MetodoInsertion(personas);
        imprimir(personas);

        int bajo = 0;
        int alto = personas.length -1;

        while(bajo <= alto){

            int centro = (bajo + alto)/2;
            int centroValor = personas[centro].getEdad() ;
            for (int i = bajo; i<=alto;i++){
                System.out.print("|" + personas[i].getEdad() + "|" );
            }
            System.out.println();

            System.out.print("bajo : " + bajo + " " +  " alto : " + alto + " " + " Centro :" + centroValor + "         " );

            if(centroValor == clave ){
                return centro;
            }

            if(centroValor > clave ){
                System.out.print("<--Izquierda" + "\n");
                System.out.println();
                alto = centro -1;

            }else{
                System.out.print("DERECHA -->" + "\n");
                bajo = centro +1;
                System.out.println();
            }
        }
        System.out.println("valor no encontardo ");
        return -1;                                        
    }




    private void MetodoInsertion(Persona[] personas){
        
        int tam= personas.length;

        for(int i =1 ;i < tam ; i++){
            Persona  clave = personas[i];
            int j = i -1;

            while(j >=0 && personas[j].getEdad() > clave.getEdad()){
                personas[j + 1] = personas[j];
                j--;
            }
            personas[j + 1] = clave;
        }


        
    }

    

}