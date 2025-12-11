public class Banco{

    public ArrayList<Conta> contas;

    public Banco(){
        this.contas = new ArrayList<>();
    }

    public void criarConta(String titular, int numeroInicial){

        Conta usuario = new Conta(titular, numeroInicial);
        contas.add(usuario);
        
    }

    public void buscarConta(int numero){

        for(Conta c: contas){
            int n = c.getNumero();

            if(n == numero){

            c.exibirInfo();

            }
        }
    }

    public void listarContas(){
        for(Conta c: contas){

            c.exibirInfo();

        }

    }

    public void depositar(int numero, double valor){

        for(Conta c: contas){

            if(c.getNumero() == numero){

                c.depositar(valor);
                return;
            }
        }
    }

    public void sacar(int numero, double valor){

        for(Conta c: contas){

            if(c.getNumero() == numero){

                c.sacar(valor);
                return;
            }
        }
    }
}