package POO_Interface;

public class Ferrari implements Veiculo {
	
	@Override
	public void ligar() {
		System.out.println("Ferrari ligando");
	}
	@Override
	public void desligar() {
		System.out.println("Ferrari desligando");
	}
	@Override
	public void manobrar() {
		System.out.println("Ferrari manobrando");
	}
	@Override
	public void engatar() {
		System.out.println("Ferrari enatada");
	}
	@Override
	public void acelerar() {
		System.out.println("Ferrari acelerar");
	}
	@Override
	public void frear () {
		System.out.println("Ferrari freando");
	}
	
}
