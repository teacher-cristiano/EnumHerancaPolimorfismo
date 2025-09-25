package application;

import entities.Conta;
import entities.ContaEmpresa;
import entities.ContaPoupanca;

public class Polimorfismo {
    public static void main(String[] args) {
        Conta x = new ContaEmpresa(100, "Sorveteria Floripa", 1000.0, 500.0);
        Conta y = new ContaPoupanca(200, "Rodrigo dos Santos", 1000.0, 0.03);

        x.saque(300.0);
        y.saque(300.0);

        System.out.println(x.getSaldo());
        System.out.println(y.getSaldo());
    }
}
