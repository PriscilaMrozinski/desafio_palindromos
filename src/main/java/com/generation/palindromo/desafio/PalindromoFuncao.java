package com.generation.palindromo.desafio;

import java.util.Scanner;

public class PalindromoFuncao {

	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);
		
		System.out.println("Digite a palavra: ");
		String palavra = leia.nextLine();
		
		// Usando StringBuilder para inverter
        String palavrainversa = new StringBuilder(palavra).reverse().toString();
        
       if (palavra.equals(palavrainversa)) {
    	   System.out.println("A palavra " + palavra + "é um palindromo");
       } else {
    	   System.out.println("A palavra " + palavra + " não é um palindromo!");
       }
       
		
       leia.close();

	}

}
