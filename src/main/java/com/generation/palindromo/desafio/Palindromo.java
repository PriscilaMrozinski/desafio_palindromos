package com.generation.palindromo.desafio;

import java.util.Scanner;

public class Palindromo {

	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);
		
		System.out.println("Digite a palavra: ");
		String palavra = leia.nextLine();
		
		char[] letras = palavra.toCharArray();
		String palavrainvertida = "";
		
		for (int i = letras.length - 1; i>=0; i--) {
			palavrainvertida += letras [i];
		}
		
		if (palavra.equals(palavrainvertida)) {
			System.out.println("A palavra " + palavra + " é um palindromo");
		}else {
			System.out.println("A palavra " + palavra + " não é um palindromo!");
		}
		
		leia.close();
		
	}

}
