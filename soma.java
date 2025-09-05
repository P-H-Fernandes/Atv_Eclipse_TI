package Myprogram;

import java.util.Scanner; 

public class soma { 

    public static void main(String[] args) { 
        
        Scanner sc = new Scanner(System.in);

        System.out.println("Por favor, digite o primeiro número:");
        
        int a = sc.nextInt();

        System.out.println("Por favor, digite o segundo número:");
        
        int b = sc.nextInt();

       
        int resp = a + b;

    
        System.out.println("A soma é: " + resp);

       
        sc.close();
    }
}