package fag;

import java.util.Scanner;

public class Caixa {
	public static void main(String[] args) {
		
		double saldo = 0; //inicia o saldo com valor 0
		Scanner scanner = new Scanner(System.in);
		boolean acertou = false;			//verifica o acerto da senha, começa tendo valor false ate acertar
		
		
		int senha = 1234;
		int tentativa = 0;			//começa sem nenhuma tentativa, pra poder operar a contagem no laço
		
		System.out.println("Area codificada!");{
			while(tentativa <=2) {
				System.out.println("insira sua senha: \n");
				int validacao = scanner.nextInt();
			
				 if(validacao != senha) {
					 System.out.println("senha incorreta!");
					 tentativa++;
				 }
				 else {
					 acertou = true;
					 System.out.println("senha correta!");
					 break;
				 }		
			}
			
			if(acertou == false) {		//se a variavel continuar false, o sistema nao deixa continuar e a operação para.
				System.out.println("\n ENCERRADO!");
				return;
			}
		}
		
		
		
	
		int escolha = 0;
		
		while(escolha !=4) {

			System.out.println("\n escolha uma opcao de entrada:\n 1-Consultar saldo \n 2-Depositar dinheiro \n 3-Sacar \n 4-Sair");
			escolha = scanner.nextInt();
			
			if(escolha == 1) {
				mostrarSaldo(saldo);
			}
			else if(escolha == 2) {
				saldo = depositar(saldo);
			}
			else if(escolha == 3) {
				saldo = sacar(saldo);
			}
			else if(escolha == 4){
				System.out.println("\n Operação encerrada!");
			}
			else {
				System.out.println("\n Opcao invalida!");		//caso o usuario entre com valor aleatorio nada a ver
			}
			
		}
		

	}
	
	
	//metodo que apura o saldo
	public static void mostrarSaldo (double saldo) {		
	System.out.println("R$: " + saldo);
		
	}
	
	//metodo que calcula os depositos 
	public static double depositar(double saldo) {		//saldo é o parametro para realizar a operação, sempre como variavel "nova"	
		Scanner scanner = new Scanner(System.in);			
		
		System.out.println("\n Digite o valor de deposito");
		double valor = scanner.nextDouble();
		
		if (valor <= 0) {
			System.out.println("\n Erro no valor de depósito, digite um valor valido!");
		}
		else {
			saldo = saldo + valor; //parametro recebendo a operação
			System.out.println("\n Seu deposito de R$ " + valor + " foi realizado!");
		}
		
		return saldo;	//retornando o parametro
		
	}
	
	//metodo que opera a operação de sacar
	public static double sacar(double saldo) {			//saldo é novamento o parametro
		double limite = 300;							//limite recebe um valor de exemplo
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("\n Digite o valor do saque: \n");
		double valorSaque = scanner.nextDouble();
	
			if(valorSaque <= 0) {
				System.out.println("\n Valor inválido! ");
			}
			else if(valorSaque > saldo ) {
				System.out.println("\n Saldo insuficiente! faça um deposito");	
			}
			else if ((valorSaque > limite) || ((saldo > limite) && (valorSaque > limite))){
				System.out.println("\n O valor ultrapassa o limite diário!");
			}
			else {
				saldo = saldo - valorSaque;
				System.out.println("\n Seu saque de R$ " + valorSaque + " foi realizado!");
			}
		
		
		return saldo;			//retorno do parametro novamente
		

	}
		

}