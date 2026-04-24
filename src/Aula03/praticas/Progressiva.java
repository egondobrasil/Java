package Aula03.praticas;

public class Progressiva {
	public static void main(String[]args) {
		int contador = 1;
		
		//Estrututa WHILE:
		while(contador<=10) {
			System.out.print(contador+",");
			contador++; //+1
		}
		
		//Estrutura DO WHILE:
		do {
			System.out.print(contador+",");
			contador++; //+1
		} while (contador<=10);
	
	}
}


// Por ser a mesma variável, o DO WHILE imprimirá uma saída a mais, resultando 11 como última saída.