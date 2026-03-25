import java.util.Scanner;

public class App {
    private static Scanner sc = new Scanner(System.in);

    
    protected static double validacaoValor() {

        double valor = 0;

        while (true) {

            try {
                System.out.println("Qual o valor da moeda:");
                valor = sc.nextDouble();
                sc.nextLine();

                if (valor > 0) {
                    return valor;
                } else {
                    System.out.println("\nError: Insira um valor maior que 0\n");
                }

            } catch (Exception e) {
                System.out.println("\nValor inválido, tente novamente!\n");
                sc.nextLine();

            }
        }

    }

    protected static int validacaoTipo() {

        int tipoMoeda = 0;

        while (true) {

            try {
                System.out.println("qual e a moeda:\n"
                        + "1. Real\n"
                        + "2. Dolar\n"
                        + "3. Euro\n");

                tipoMoeda = sc.nextInt();
                sc.nextLine();

                if (tipoMoeda > 0 && tipoMoeda < 4) {
                    return tipoMoeda;
                } else {
                    System.out.println("\nError: moeda invalida!\n");
                }

            }

            catch (Exception e) {
                System.out.println("\nError: digite uma moeda valida\n");
                sc.nextLine();
            }
        }
    }

    public static void main(String[] args) throws Exception {
        cofrinho cofre = new cofrinho();
        String opcoes[] = { "1", "2", "3", "4", "5" };

        // programa principal
        while (true) {

            System.out.println("-------------------------------");
            System.out.println("qual operação deseja realizar:\n"
                    + "\n" + opcoes[0] + ".adicionar moeda\n"
                    + "\n" + opcoes[1] + ".remover moeda\n"
                    + "\n" + opcoes[2] + ".listar moeda\n"
                    + "\n" + opcoes[3] + ".converter total para real \n"
                    + "\n" + opcoes[4] + ".sair");
            System.out.println("-------------------------------");

            String opcao = sc.nextLine();

            switch (opcao) {

                case "1":
                    double valor = validacaoValor();
                    int tipoMoeda = validacaoTipo();

                    cofre.adicionarMoeda(valor, tipoMoeda);
                    break;

                case "2":
                    double valorRemovido = validacaoValor();
                    int moedaRemovida = validacaoTipo();

                    String mens = cofre.removerMoeda(valorRemovido, moedaRemovida);
                    System.out.println(mens);
                    break;

                case "3":
                    cofre.listarMoedas();
                    break;

                case "4":
                    String conversao = cofre.totalConvertido();
                    System.out.println(conversao);
                    break;

                case "5":
                    System.out.println("saindo do programa...");
                    break;

                default:
                    System.out.println("Error: coloque uma opção valida");
                    break;
            }

            if (opcao.equals("5")) {
                break;
            }

        }
        sc.close();
    }

}