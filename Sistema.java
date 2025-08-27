package POO_Interface;

public class Sistema implements Computador{
	
	
	@Override
	public void Ligar() {
		System.out.println("Ferrari ligando");
	}
	
	@Override
	public void Desligar() {
		System.out.println("Ferrari desligando");
	}
	
	@Override
	public void Reiniciar() {
		System.out.println("Ferrari manobrando");
	}
	
	@Override
	public void CarregarSistema() {
		System.out.println("Ferrari enatada");
	}
}
