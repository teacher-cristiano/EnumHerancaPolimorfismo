package application;

import entities.ContaEmpresa;
import entities.ContaPoupanca;

public class ProgramHeranca {
    public static void main(String[] args) {
        ContaEmpresa contaEmpresa = new ContaEmpresa();

        contaEmpresa.setNumero(101);
        contaEmpresa.setTitular("João Francisco Silva");
        contaEmpresa.setSaldo(1000.0);

        contaEmpresa.deposito(100.0);

        System.out.println(contaEmpresa);

//        ===============================

        ContaEmpresa contaEmpresa1 = new ContaEmpresa(102, "Joana de Faria", 1000.0, 2000.0);

        contaEmpresa1.emprestimo(500.0);

        System.out.println(contaEmpresa1);

//        ===============================

        ContaPoupanca contaPoupanca = new ContaPoupanca(202, "Maria de Abreu", 500.0, 0.05);

        contaPoupanca.saldoPoupanca();

        System.out.println(contaPoupanca);
    }
}
