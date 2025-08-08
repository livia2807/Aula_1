package Exececao;

import java.util.Scanner;

public class Atividade_3 {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		double nota = 0;

		try {
			System.out.println("Digite uma nota: ");
			nota = ler.nextDouble();
		} catch (Exception erro) {
			System.out.println("Apenas números!");
			System.exit(0);
		}
		if (nota >= 6) {
			System.out.println("Aprovado!!!");
		} else if (nota < 6 && nota >= 4) {
			System.out.println("Exame!");
		} else {
			System.out.println("Reprovado");
		}
	}

}
