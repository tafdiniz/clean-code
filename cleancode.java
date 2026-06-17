package cleancode;

import java.util.Scanner;

public class cleancode {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);

		System.out.println("Informe um valor: ");
		int numero = ler.nextInt();

		if (numero % 5 == 0)
			System.out.println("O número " + numero + " é multiplo de 5");
		else
			System.out.println("O número " + numero + " não é multiplo de 5");
		ler.close();
	}
}