package SintaxeBasic;

public class TiposPrimitivos {
	float pi = 3.1392030f; // Igual o long, mas para valores com casa decimais e no final o "f" ou "F"
	
	public static void main(String[] args) {
		long population = 3_0000_00000l; // Para valores do tipo inteiro e grande usamos o long e no final do numero o "l" ou "L"
		double soma = 0.1 + 0.2; // usado para guardar pontos flutuantes, mas ruim para guardar numero com 2 casa decimais ex.: R$
		char teste = 'a' + 1; // Apesar de ser um caracter, o Char usar inteiros para representar eles podendo assim usar numeros
		int x = (int) 5.99; // Casting 
		byte b = 127;
		b++;
		/* System.out.println(b);
		System.out.println(Integer.toBinaryString(-128));
		String s = "OLA";
		s = s + "MUNDO";
		System.out.println(s);
		System.out.println("A" + "B"); 
		char caracter = 'a';
		System.out.println(caracter);
;		System.out.println('A' + "B");
		 */
		char letra = 'A';
		int codigo = letra; // Widening casting implícito
		System.out.println("A letra é: " + letra);
		System.out.println("O código numérico é: " + codigo);
		System.out.println("A próxima letra é: " + (char)(letra + 1));
		int literal = 0b00010;
		double notation = 2.e32;
		System.out.println(args[1] + args[0]);
	}

}
