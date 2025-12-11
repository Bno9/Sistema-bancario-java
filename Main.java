import java.util.Scanner;
import java.util.ArrayList;



public class Main{

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Banco b = new Banco();

        int opcao;

        do{
            menu();
            opcao = sc.nextInt();

            if(opcao == 1){
                b.criarConta("teste", 4124);

            }

            else if(opcao == 2){
                b.depositar(4124, 55);
                
            }

            else if(opcao == 3){
                b.sacar(4124, 23);
                
            }

            else if(opcao == 4){
                b.listarContas();
                
            }
        }while(opcao != 5);
        
    }




    public static void menu(){
        System.out.println("""
        ===== BANCO =====
1 - Criar conta
2 - Depositar
3 - Sacar
4 - Listar contas
5 - Sair
Escolha uma opção:
""");
    }

}