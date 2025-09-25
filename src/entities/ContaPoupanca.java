package entities;

public final class ContaPoupanca extends Conta {
    private Double rendimento;

    ContaPoupanca(){
        super();
    }

    public ContaPoupanca(Integer numero, String titular, Double saldo, Double rendimento) {
        super(numero, titular, saldo);
        this.rendimento = rendimento;
    }

    public Double getRendimento() {
        return rendimento;
    }

    public void setRendimento(Double rendimento) {
        this.rendimento = rendimento;
    }

    public void saldoPoupanca(){
        saldo += saldo * rendimento;
    }

    @Override
    public void saque(double quantia){
        saldo -= quantia;
    }
}
