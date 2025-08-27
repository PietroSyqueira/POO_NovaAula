package POO_Interface;

public class Lobo implements Animal00 {
	@Override
	public void dormir() {
	 System.out.println("O lobo está dormindo");
 }
	
	@Override
	public void caminhar() {
		System.out.println("Lobo caminhando");
	}
	@Override
	public void correr() {
		System.out.println("Lobo correndo");
	}
	
	@Override
	public void emitirSom() {
		System.out.println("Lobo uivando");
	}
}
