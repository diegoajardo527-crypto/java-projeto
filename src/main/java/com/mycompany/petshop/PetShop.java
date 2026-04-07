/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.petshop;

/**
 *
 * @author DIEGOAJARDODOSSANTOS
 */
import java.util.Scanner;
public class PetShop {

    public static void main(String[] args) {
        
      Scanner sc = new Scanner(System.in);
      
      System.out.println("Digite o nome do seu pet");
      String nome = sc.nextLine();
      
      
        System.out.println("escolha a especie:");
        System.out.println("1 - Cachorro");
        System.out.println("2 - Gato");
        
        int opcao = sc.nextInt();
        Pet p; 
        if (opcao == 1) {
        p = new Cachorro(nome);
    }else {
     p = new Gato(nome);       
    }
p.emitirSom();
    }
}
