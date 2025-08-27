package POO_Interface;

public class ObjetoCadeira {

	public static void main(String[] args) {
		cadeira_azul cadeira = new cadeira_azul();
		
		cadeira.arrastar();
		cadeira.descer();
		cadeira.levantar();
		cadeira.sentar();
	}

}
