package Exececao;

import java.util.Scanner;

public class Atividade_5 {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);

		try {
			System.out.println("Escolha um número entre 1 a 3: ");
			int num = ler.nextInt();

			switch (num) {
			case 1:
				System.out.println("O número escolhido foi: 1.");
				break;

			case 2:
				System.out.println("O número escolhido foi: 2.");
				break;
			case 3:
				System.out.println("O número escolhido foi: 3.");
				break;
			default:
				System.out.println("O número escolhido é inválido! Digite um número entre 1 a 3.");
			}
		} catch (Exception e) {
			System.out.println("Erro: Insira apenas números inteiros válidos!");
		}
		ler.close();

	}

}
