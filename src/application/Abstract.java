package application;

import entities.Conta;
import entities.ContaEmpresa;
import entities.ContaPoupanca;

import java.util.ArrayList;
import java.util.List;

public class Abstract {
    public static void main(String[] args) {
        //Conta conta1 = new Conta(100, "Fábio Almeida", 1000.0);
        Conta conta2 = new ContaEmpresa(200, "Chopperia da Ilha", 1000.0, 1000.0);
        Conta conta3 = new ContaPoupanca(300, "Maria Joaquina", 800.0, 0.03);

        conta2.saque(100.0);
        conta3.saque(100.0);

        System.out.println("Conta 2 " + conta2.getSaldo());
        System.out.println("Conta 3 " + conta3.getSaldo());

//        ===================================================

        List<Conta> lista = new ArrayList<>();
        lista.add(new ContaPoupanca(301, "Thiago Mendonça", 600.0, 0.01));
        lista.add(new ContaEmpresa(201, "Eletro Floripa", 6000.0, 10000.00));
        lista.add(new ContaEmpresa(202, "Escola de Inglês", 3000.0, 8000.00));

        double soma = 0.0;
        for(Conta c : lista){
            soma += c.getSaldo();
        }

        System.out.println("Total de saldo: R$ " + String.format("%.2f", soma));

        for(Conta c : lista){
            c.deposito(100.0);
        }

        for(Conta c : lista){
            System.out.println(c.getTitular() + " = R$ " + String.format("%.2f", c.getSaldo()));
        }
    }
}
