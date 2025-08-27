package POO_Interface;

public class cadeira_azul implements Cadeira {
	@Override
	public void arrastar() {
	 System.out.println("A cadeira esta arrastando");
 }
	
	@Override
	public void levantar() {
		System.out.println("Cadeira arrastando");
	}
	@Override
	public void sentar() {
		System.out.println("Lobo correndo");
	}
	
	@Override
	public void descer() {
		System.out.println("Lobo uivando");
	}
}
