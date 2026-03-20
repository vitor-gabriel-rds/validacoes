package com.sgc.app;
import com.sgc.modelos.Celular;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Digite a marca do celular: ");
        String marca = teclado.nextLine();

        System.out.print("Digite o modelo: ");
        String modelo = teclado.nextLine();

        System.out.print("Digite a bateria atual: ");
        int bateria = teclado.nextInt();

        Celular meuCel = new Celular(marca, modelo, bateria);   
        
        System.out.println("\n--- Dados Criados ---");
        System.out.println(meuCel);
        
        teclado.close();
    }
}
