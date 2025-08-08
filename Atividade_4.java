package Exececao;

import java.util.Scanner;

public class Atividade_4 {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		double v1 = 0, v2 = 0, v3 = 0;
		try {
			System.out.print("Informe o valor 1: ");
			v1 = ler.nextDouble();
			System.out.print("Informe o valor 2: ");
			v2 = ler.nextDouble();
			System.out.print("Informe o valor 3: ");
			v3 = ler.nextDouble();
			if (v1 == v2 && v1 == v3)
				System.out.print(" Todos Iguais");
			else if (v1 > v2 && v1 > v3)
				;
			else if (v2 > v3)
				System.out.print(" 0 2° Valor é o Maior" + v2);
			else
				System.out.print(" D 3° Valor é o Maior 11" + v3);

		} catch (Exception e) {
			System.out.println("Erro: Insira apenas números válidos!");
			ler.close();

		}

	}
}
