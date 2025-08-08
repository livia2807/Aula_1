package Exececao;

import java.util.Scanner;

public class Exemplo_1 {

	public static void main(String[] args) {
		int a, b, c;
		Scanner ler = new Scanner(System.in);
		a = 10;
		System.out.println("Digite um número: ");
		b = ler.nextInt();
		c = a / b;
		System.out.println("Valor de C é igual a : " + c);

	}

}
