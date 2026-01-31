/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package todo;

import java.util.Scanner;

/**
 *
 * @author Pc8
 */
public class Todo {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner (System.in);
        
        System.out.println("Ingresa el número de acuerdo con la operación que quieras realizar: ");
        System.out.println("(1)suma");
        System.out.println("(2)resta");
        System.out.println("(3)multiplicacion");
        System.out.println("(4)divicion");
        System.out.println("(5)raiz");
        System.out.println("(6)# al cuadrado");
        
        int opcion = sc.nextInt();
        
        switch (opcion){
            case 1:
                System.out.println("Suma");
                System.out.println("Ingesa tu primer valor");
                int sa = sc.nextInt();
                System.out.println("Ingesa tu segundo valor");
                int sb = sc.nextInt();
                /*Suma suma = new Suma();
                System.out.println("El resultado de la suma es "+suma.resultado(sa, sb));*/
                break;
                
            case 2:
                System.out.println("Resta");
                System.out.println("Ingesa tu primer valor");
                int ra = sc.nextInt();
                System.out.println("Ingesa tu segundo valor");
                int rb = sc.nextInt();
                /*Resta resta = new Resta();
                System.out.println("El resultado de la suma es "+resta.resultado(ra, rb));*/
                break;
                
            case 3:
                System.out.println("Multiplicación");
                System.out.println("Ingesa tu primer valor");
                int ma = sc.nextInt();
                System.out.println("Ingesa tu segundo valor");
                int mb = sc.nextInt();
                /*Multi multi = new Multi();
                System.out.println("El resultado de la suma es "+Multi.resultado(ma, mb));*/
                break;
        }
        
    }
    
}
