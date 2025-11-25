package com.generation.palindromo.desafio;

import java.util.Scanner;

public class PalindromoFuncao {

	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);
		
		System.out.println("Digite uma palavra ou frase: ");
		String palavra = leia.nextLine();
		
		String palavratratada = palavra.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
		String palavrainversa = new StringBuilder(palavratratada).reverse().toString();
		
		
		System.out.println("");
        System.out.println("--- A PALAVRA OU FRASE É UM PALÍNDROMO? ---");
        
        
        if (palavratratada.equals(palavrainversa)) {
        	System.out.println("\"" + palavra + "\" é um palíndromo!");
        	} else {
        		System.out.println("\"" + palavra + "\" não é um palíndromo!");
        		}
        leia.close();

	}

}

//Observações:
//String palavratratada = palavra.replaceAll("\\s+", "").toLowerCase(); -- ("\\s+", ""): remove espaço em branco

//Lembrar! equals() : compara o conteúdo/valor dos objetos.

// StringBuilder: ferramenta para manipular strings 
// append: Adicionar texto
// insert: Inserir texto no meio
// replace: Substituir parte do texto
// delete: Remover parte do texto
// reverse: Inverter o texto
