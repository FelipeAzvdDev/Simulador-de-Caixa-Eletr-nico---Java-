import java.util.Scanner;

public class Caixa{
    public static void main(String[] args){

        System.out.println("=== Cadastro no caixa eletronico=== \n");
        
        Scanner caixa = new Scanner(System.in);
        int opcoes = 0;

        System.out.println("digite seu nome: ");
        String nome = caixa.nextLine();

        String senha;
        do {
            System.out.println("Digite uma senha de até 6 digitos: ");
            senha = caixa.nextLine();
        } while (senha.length() == 0 || senha.length() > 6);

        String confirmarSenha;

        do {
            System.out.println("\nCconfirme sua senha de acesso:");
            confirmarSenha = caixa.nextLine();
        } while(!senha.equals(confirmarSenha));

        System.out.println("\nSenha confirmada");
        System.out.println("\nCadastro criado com sucesso!");

        System.out.println("\n=== Login de usuario ===");

       String loginSenha;

       do{
            System.out.println("\ndigite a sua senha: ");
            loginSenha = caixa.nextLine();
       }while(!senha.equals(loginSenha));

        System.out.println("login feito com sucesso!");

        System.out.println("digite seu saldo atual: ");
        double saldo = caixa.nextDouble();
        caixa.nextLine();

        //opções do caixa bancario//

        while (opcoes != 4){

            System.out.println("1: Consultar saldo atual");
            System.out.println("2: receber valor");
            System.out.println("3: transferir valor");
            System.out.println("4: sair");


                System.out.println("\ndigite a opção desejada: \n");
                opcoes = caixa.nextInt();
                caixa.nextLine();

            switch (opcoes) {

                case 1:

                    System.out.println("seu saldo atual é: " + saldo);
                    break;

                case 2:
                    System.out.println("Insira o valor que deseja receber: ");
                    double valorReceber = caixa.nextDouble();
                    caixa.nextLine();
                    saldo += valorReceber;
                    System.out.println("\nSeu saldo atual é: " + saldo);
                    break;

                case 3:
                    System.out.println("insira o valor que deseja transferir: ");
                    double valorTransferido = caixa.nextDouble();
                    caixa.nextLine();
                    if (valorTransferido > saldo){
                        System.out.println("\nvalor a ser transferido é maior que o saldo atual\n");
                    }

                    else{
                    saldo -= valorTransferido;
                    System.out.println("\nseu saldo atual é " + saldo);
                    }
                    
                    break;

                case 4: 
                    System.out.println("\nfinalizado\n");
                    break;

                default:
                    System.out.println("opção invalida!");
                    break;
                   

                
            }           
           
        }

        caixa.close();
        
    }
}