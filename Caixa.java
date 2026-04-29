import java.util.Scanner;

public class Caixa{
    public static void main(String[] args){

        System.out.println("=== Cadastro no caixa eletronico=== \n");
        
        Scanner caixa = new Scanner(System.in);
        int opcoes = -1;

        System.out.println("digite seu nome: ");
        String nome = caixa.nextLine();

        String senha;
        do {
            System.out.println("digite uma senha de 6 digitos");
            senha = caixa.nextLine();
        } while (senha.length() != 6 );

        String confirmarSenha;

        do {
            System.out.println("\nConfirme sua senha de acesso:");
            confirmarSenha = caixa.nextLine();
            if (!confirmarSenha.equals(senha)){
                System.out.println("Senha incorreta! Tente novamente: ");
            }
        } while(!senha.equals(confirmarSenha));

        System.out.println("\nSenha confirmada");
        System.out.println("\nCadastro criado com sucesso!");

        System.out.println("\n=== Login de usuario ===");

       String loginSenha;

       do{
            System.out.println("\ndigite a sua senha: ");
            loginSenha = caixa.nextLine();
            if (!senha.equals(loginSenha)){
                System.out.println("Senha incorreta, tente novamente: ");
                }
       }while(!senha.equals(loginSenha));

        System.out.println("\n login feito com sucesso! \n");

        System.out.println("digite seu saldo atual: ");
        double saldo = caixa.nextDouble();
        caixa.nextLine();

        //opções do caixa bancario//

        System.out.println("\n === MENU DE OPÇÕES === \n");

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
                    if (valorReceber <= 0) {
                        System.out.println("valor é menor que 0.");
                    }
                    else{
                        saldo += valorReceber;
                    }
                        System.out.println("\nSeu saldo atual é: " + saldo);
                    break;

                case 3:
                    System.out.println("insira o valor que deseja transferir: ");
                    double valorTransferido = caixa.nextDouble();
                    caixa.nextLine();
                    if (valorTransferido > saldo || valorTransferido < 0 ){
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
