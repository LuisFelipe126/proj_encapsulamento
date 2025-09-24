package encapsulamento.objetoContaBancaria;

import java.util.Scanner;

import encapsulamento.contaBancaria.ContaBancaria;

public class ObjetoContaBancaria {
	static Scanner ler = new Scanner(System.in);
	static double dep, sac;

	public static void main(String[] args) {

		ContaBancaria conta = new ContaBancaria(1000.0);

		System.out.println("seu saldo é: " + conta.getSaldo());

		System.out.println("quanto deseja depositar?");
		dep = ler.nextDouble();
		conta.depositar(dep);
		System.out.println("seu novo saldo é: " + conta.getSaldo());

		System.out.println("quanto deseja sacar?");
		sac = ler.nextDouble();
		conta.sacar(sac);
		System.out.println("seu novo saldo é: " + conta.getSaldo());

	}

}
