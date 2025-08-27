package POO_Interface;

public class ObjetoContas {

	public static void main(String[] args) {
		contas calculo = new contas();
		
		
		calculo.lendovalores();
		System.out.println("A soma é igual a " + calculo.somar());
		System.out.println("A subtração é igual a " + calculo.subtrair());
		System.out.println("A multiplicação é igual a " + calculo.multiplicar());
		System.out.println("A divisão é igual a " + calculo.dividir());
		System.out.println("O expoente é igual a " + calculo.expoente());

	}

}
