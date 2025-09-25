package application;

import entities.Conta;
import entities.ContaEmpresa;
import entities.ContaPoupanca;

public class UpDownCasting {
    public static void main(String[] args) {
        Conta conta = new Conta(100, "José Arnaldo", 850.00);
        ContaEmpresa contaEmpresa = new ContaEmpresa(200, "Fábrica de Brinquedos", 1000.0, 1000.0);

        //UPCASTING - POLIMORFISMO
        Conta cliente1 = contaEmpresa;
        Conta cliente2 = new ContaEmpresa(202, "Brinquedos Floripa", 500.0, 500.0);
        Conta cliente3 = new ContaPoupanca(300, "Maria de Lourdes", 800.0, 0.01);

        cliente1.saque(300.0);

        System.out.println(cliente1.getSaldo());
        System.out.println(cliente2.getTitular());

        //DOWNCASTING
        ContaEmpresa conta1 = (ContaEmpresa) cliente2;
        conta1.emprestimo(300.0);
        System.out.println(conta1.getSaldo());

        //utilizando instanceof
        //ContaEmpresa conta2 = (ContaEmpresa) cliente3;
        if(cliente3 instanceof ContaEmpresa){
            ContaEmpresa conta2 = (ContaEmpresa) cliente3;
            conta2.emprestimo(100.0);
            System.out.println("=====================");
            System.out.println(conta2.getSaldo());
        }
        if(cliente3 instanceof ContaPoupanca){
            ContaPoupanca conta2 = (ContaPoupanca) cliente3;
            conta2.saldoPoupanca();
            System.out.println("=====================");
            System.out.println(conta2.getSaldo());
        }


    }
}
