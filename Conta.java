public class Conta{

    private String titular;
    private int numero;
    private double saldo;

    public Conta(String titular, int numero){
        this.titular = titular;
        this.numero = numero;
        this.saldo = 0;
    }

    public double getSaldo(){
        return this.saldo;

    }

    public double getNumero(){
        return this.numero;
    }

    public void exibirInfo(){
        System.out.println("Número da conta: " + this.numero + " Titular: " + this.titular + " R$"+ this.saldo);
    }

    public void depositar(double valor){
        if(valor <= 0){
            System.out.println("Coloque um valor acima de 0");
            return;
        }
        this.saldo += valor;
    }

    public void sacar(double valor){
        if(valor > this.saldo){
                    System.out.println("Saldo insuficiente");
                    return;
                }
        this.saldo -= valor;
    }

}