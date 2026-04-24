package aula05.praticas;

public class Calculadora {

	public static  int somar(int x, int y) {int resultadoSoma =  x + y;return resultadoSoma;}
	public static  int multiplicar(int x, int y) {int resultadoMultiplicacion =  x * y;return resultadoMultiplicacion;}
	public static  int subtrair(int x, int y) {int resultadoSubtrair =  x - y;return resultadoSubtrair;}
	
	public static  double dividir(double x, double y){if (x==0) {System.out.println("O denominador não pode ser zero.");return 0;}
	double resultadoDividir =  x / y;return resultadoDividir;}
		
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		

		
		int primeiroNumero = 10;
		int segundoNumero = 20;
		
		System.out.println("Resultado: " + somar(10,20));
		System.out.println("Resultado: " + somar(5,6));
		System.out.println("Resultado: " + somar(2,3));
		System.out.println("Resultado: " + somar(690,587));
		System.out.println("Resultado: " + multiplicar(10,10));
		
		//Utilizando o retorno da soma:
		System.out.println("Resultado: " + somar(50,100)*5);
		
		
		
		System.out.println("Resultado: " + multiplicar(5,7));
		
		//Utilizando o retorno da multiplicação:
		System.out.println(multiplicar(5, 2)*4);
		
		
		System.out.printf("%.2f%n",dividir(5,3)); //printf é usadso para quando precisar formatar a string, caso contrário, pode usar println
		System.out.println(Math.ceil(dividir(5,3))); //Arredondando o resultado para o inteiro posterior.
		System.out.println(Math.floor(dividir(5,3))); //Arredondando o resultado para o inteiro anterior.
		
		System.out.println(dividir(5,0));
		
		
	}

}
