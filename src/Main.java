import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        double saldo = 2500;
        String nome = "Isa Maia";
        String tipoConta = "Corrente";
        int opcao = 0;

        String extrato = String.format("""
                *************************************************************
                Dados iniciais do cliente:
                Nome: %s
                Tipo Conta: %s
                Saldo inicial: R$ %.2f
                *************************************************************
                """, nome, tipoConta, saldo);

        String menu = """
                Operações
                1 - Consultar saldos
                2 - Receber valor
                3 - Transferir valor
                4 - Sair
                """;

        System.out.println(extrato);
        Scanner sc = new Scanner(System.in);
     while (opcao != 4) {
         System.out.println(menu);
         System.out.println("Digite a opção desejada: ");
         opcao = sc.nextInt();

         switch (opcao) {
             case 1:
                 System.out.println("O saldo atual é: R$ " + saldo);
                 break;

             case 2:
                    System.out.println("Digite o valor a receber: ");
                    double valorReceber = sc.nextDouble();
                    saldo += valorReceber;
                    System.out.println("Valor recebido com sucesso! Saldo atualizado: R$ " + saldo);
                    break;
             case 3:
                 System.out.println("Informe o valor a transferir: ");
                 double valorTransferir = sc.nextDouble();
                 if (valorTransferir > saldo) {
                     System.out.println("Não há saldo suficiente para transferir!");
                     break;
                 }
                 saldo -= valorTransferir;
                 System.out.println("Valor transferido com sucesso! Saldo atualizado: R$ " + saldo);
                 break;
             default:
                 if (opcao != 4) {
                     System.out.println("Opção inválida. Tente novamente.");
                 }
         }
     }
        System.out.println("saindo...");
    }
}