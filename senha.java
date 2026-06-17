package cleancode;

import java.util.Scanner;

public class senha {

	public static void main(String[] args) {

		Scanner ler = new Scanner(System.in);

		System.out.println("Cadastre uma senha ( Apenas Números ): ");
		int senhaMestre = ler.nextInt();

		System.out.println("Digite um número: ");
		double n1 = ler.nextDouble();

		System.out.println("Digite outro número: ");
		double n2 = ler.nextDouble();

		System.out.println("Digite a sua senha para desbloquear a soma: ");
		int senhaTentativa = ler.nextInt();

		if (senhaTentativa == senhaMestre)
			System.out.println("A soma é: " + (n1 + n2));
		else
			System.out.println("Erro! Senha errada!");
		ler.close();
	}

}
