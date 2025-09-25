package application;

import entities.Conta;
import entities.ContaEmpresa;
import entities.ContaPoupanca;

public class Sobreposicao {
    public static void main(String[] args) {
        Conta saqueConta = new Conta(1001, "Paulo Almeida", 1000.0);
        saqueConta.saque(100.0);
        System.out.println("Conta: " + saqueConta.getSaldo());

        Conta saqueEmpresa = new ContaEmpresa(2001, "Maria Coxinha", 1000.0, 500.0);
        saqueEmpresa.saque(100.0);
        System.out.println("Conta Empresa: " + saqueEmpresa.getSaldo());

        Conta saquePoupanca = new ContaPoupanca(3001, "João Batista", 1000.0, 0.01);
        saquePoupanca.saque(100.0);
        System.out.println("Conta Poupança: " + saquePoupanca.getSaldo());

    }
}
