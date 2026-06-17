package cleancode;

import java.util.Scanner;

public class JuntaVetores {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);

		int[] a = new int[2];
		int[] b = new int[2];

		int[] c = new int[4];

		// Ler vetor 1
		for (int i = 0; i < 2; i++) {
			System.out.println("Informe o " + i + "º valor: ");
			a[i] = ler.nextInt();
		}
		// Ler vetor 2
		for (int i = 0; i < 2; i++) {
			System.out.println("Informe o " + i + "º valor: ");
			b[i] = ler.nextInt();
		}
		// Juntar vetores
		for (int i = 0; i < 4; i++) {
			c[i] = a[i];
			c[i + 2] = b[i];
		}
		// Resultado
		for (int i = 0; i < 4; i++) {
			System.out.println("Informe o " + i + "º valor: " + c[i]);
		}
		ler.close();
	}
}