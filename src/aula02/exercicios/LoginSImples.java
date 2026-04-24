package aula02.exercicios;
import java.util.Scanner;
public class LoginSImples {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Digite o nome de usuário: ");
		String nome = sc.next();
		
		System.out.print("Digite sua senha: ");
		int senha = sc.nextInt();
		
		if ((nome.equals("admin")) && (senha==123)) {
			System.out.print("Login efetuado com sucesso!");
		}else{
			System.out.print("Acesso negado!");
			
		}
		sc.close();	
	}
}
