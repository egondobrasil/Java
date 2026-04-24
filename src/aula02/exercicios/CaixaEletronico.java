package aula02.exercicios;
import java.util.Scanner;
public class CaixaEletronico {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		double saldo = 500;
		
		System.out.println("_____Caixa Eletrônico_____");
		System.out.print("Digite o valor do Saque: ");
		double valorSaque = sc.nextDouble();
		if(valorSaque%10!=0) {
			System.out.println("Erro: o valor deve ser múltiplo de 10.");
		}else if (valorSaque>saldo) {
			System.out.print("Erro: Saldo Insuficiente");
		}else{
			saldo = saldo-valorSaque;
			System.out.println("Saque Realizado com sucesso!");
			System.out.println("Novo saldo: "+saldo);
		}
			sc.close();
	}

}