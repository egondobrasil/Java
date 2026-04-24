package Aula03.praticas;

public class SomaTotal {
	public static void main(String[]args) {
		//Estrutura WHILE:
				int contador = 1;
				int soma = 0;
				
				while(contador<=5){System.out.println(contador+"...");soma = soma+contador;contador++;}
				System.out.println("A soma de todos os valores é: "+soma);
				
				//Estrutura WHILE:
				int contador2 = 1;
				int soma2 = 0;
				do {System.out.println(contador2+"...");soma2 = soma2+contador2;contador2++;
				} while (contador2<=5);System.out.println("A soma de todos os valores é: "+soma);
				
	}
}
