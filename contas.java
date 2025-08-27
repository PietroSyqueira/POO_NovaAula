package POO_Interface;

import java.util.Scanner;

public class contas {
	
	double a, b, c;
	public void lendovalores() {
	Scanner ler = new Scanner(System.in);
	System.out.println("Informe o primeiro valor");
	a = ler.nextDouble();
	System.out.println("Informe o segundo valor");
	b = ler.nextDouble();
	}
	public double somar() {
	return c = a + b;
	}
	public double subtrair() {
	return c = a - b;
	}
	public double multiplicar() {
	return c = a * b;
	}
	public double dividir() {
	return c = a / b;
	}
	public double expoente() {
	return c = Math.pow(a, b);
	}
}
