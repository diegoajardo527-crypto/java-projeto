/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.petshop;

/**
 *
 * @author DIEGOAJARDODOSSANTOS
 */
public class Cachorro extends Pet{
    
    public Cachorro (String nome) {
        super(nome);
        
    }
    @Override
    public void emitirSom() {
    System.out.println("O cachorro " + nome + "diz; AU AU!");
}
          
}
