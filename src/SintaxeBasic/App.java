package SintaxeBasic;

public class App {
	public static void main(String[] args) {
		Variaveis vars = new Variaveis();
		Variaveis vars2 = new Variaveis();
		vars.setCount(); 
		vars2.setCount();
		vars2.saudacao();
		// vars.defineName("Variavel de Instancia");
		vars2.defineName("NAO GOSTO DE WESLEY!");
		vars.setName();
		vars2.setName();
	}
}