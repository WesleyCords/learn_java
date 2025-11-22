package SintaxeBasic;

public class Variaveis {
	private String name = "Wesley com teste 2"; // variavel para todas as instancias (new Classe)
	public static int count = 20; // Variavel para todas as instancia e de valor unico/igual para elas
	public static final String SAUDACAO = "Módulo sobre Váriaveis!"; // Mesma coisa do static, mas com o "final" ele é imutavel
	
	public void defineName(String nameTemp) {
		name = nameTemp; // Variavel e Parementro local que "encerra o uso" assim que o motodo encerra
	}
	
	public void setCount() {
		System.out.println(count);
	}
	public void setName() {
		System.out.println(name);
	}
	public void saudacao() {
		System.out.println(SAUDACAO);
	}
}
