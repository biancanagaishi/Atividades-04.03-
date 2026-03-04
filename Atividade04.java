package atividades;

import java.util.Scanner;

public class Atividade04 {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner ler = new Scanner(System.in);

		System.out.println("Digite uma string: ");
		String frase = ler.nextLine();

		// Imprimir o tamanho da string
		System.out.println("Tamanho da string: " + frase.length());

		// Obter o caractere na posição informada pelo usuário
		System.out.println("Digite a posição do caractere que deseja obter: ");
		int posicao = ler.nextInt();
		char caractere = frase.charAt(posicao);
		System.out.println("Caractere na posição " + posicao + ": " + caractere);

		// Verificar se a string é igual a "Olá, mundo!"
		boolean igual = frase.equals("Olá, mundo!");
		System.out.println("A string é igual a 'Olá, mundo!'? " + igual);

		ler.close();
	}
}
