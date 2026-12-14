import java.util.Scanner;

public class sistemaMercado {
    public static void main (String[] args){
        Scanner leitor = new Scanner (System.in);

        //Valor Compra
        double valorPagar = 0;
        double valorTotal = 0;
        double valorPagarDesconto = 0;
        double valorDesconto = 0;
        int quantidadeProduto;
        double pesoProduto = 0;

        //Produtos Unitário
        double arroz = 11.90;
        double frango = 14.90;
        double acucar = 10.90;
        double biscoito = 3.89;
        double batataPalha = 7.90;
        double ovo = 12.90;

        //Produtos a Kilos
        double limao = 4.90;
        double tomate = 22.50;
        double cebola = 9.90;
        double manga = 5.90;



        //Menu Sistema
        System.out.println();
        System.out.println("========================================");
        System.out.println("       Bem vindo ao SuperMercado");
        System.out.println("========================================");
        System.out.println("");
        System.out.println("                 Menu");
        System.out.println("");
        System.out.println("1 - Frango (R$ 14.90) ");
        System.out.println("2 - Açúcar (R$ 10.90) ");
        System.out.println("3 - Biscoito (R$ 3.89) ");
        System.out.println("4 - Batata Palha (R$ 7.90) ");
        System.out.println("5 - Ovo (R$ 12.90) ");
        System.out.println("6 - Arroz (R$ 11.90) ");
        System.out.println("0 - Sair ");
        System.out.println("9 - Produto a Peso. ");
        System.out.println("");
        System.out.print("Opção: ");
        int escolhaOpcao = leitor.nextInt();

        //Menu de Escolhas Produtos
        while (escolhaOpcao != 0){

            //Escolha de Produtos a KILOS
            if (escolhaOpcao == 9){

                System.out.println();
                System.out.println("Limão (R$ " + limao + ")");
                System.out.println("Tomate (R$ " + tomate + ")");
                System.out.println("Cebola (R$ " + cebola + ")");
                System.out.println("Manga (R$ " + manga + ")");

                System.out.println();

                System.out.print("Digite o Produto: ");
                String digiteProduto = leitor.next();

                switch (digiteProduto){

                    case "Limão":
                        System.out.println();
                        System.out.println("Limão Selecionado");
                        System.out.print("Digite o Peso do produto: ");
                        pesoProduto = leitor.nextFloat();
                        valorTotal = valorTotal + (pesoProduto * limao);
                        System.out.printf("Valor Total: %.2fR$%n", valorTotal);
                        break;

                    case "Tomate":
                        System.out.println();
                        System.out.println("Tomate Selecionado");
                        System.out.print("Digite o Peso do produto: ");
                        pesoProduto = leitor.nextFloat();
                        valorTotal = valorTotal + (pesoProduto * tomate);
                        System.out.printf("Valor Total: %.2fR$%n", valorTotal);
                        break;

                    case "Cebola":
                        System.out.println();
                        System.out.println("Cebola Selecionado");
                        System.out.print("Digite o Peso do produto: ");
                        pesoProduto = leitor.nextFloat();
                        valorTotal = valorTotal + (pesoProduto * cebola);
                        System.out.printf("Valor Total: %.2fR$%n", valorTotal);
                        break;

                    case "Manga":
                        System.out.println();
                        System.out.println("Manga Selecionado");
                        System.out.print("Digite o Peso do produto: ");
                        pesoProduto = leitor.nextFloat();
                        valorTotal = valorTotal + (pesoProduto * manga);
                        System.out.printf("Valor Total: %.2fR$%n", valorTotal);
                        break;

                }
            }

            //Escolha Produtos UNITÁRIOS.
            switch (escolhaOpcao){

                case 1:
                    System.out.println();
                    System.out.println("Frango Selecionado");
                    System.out.print("Quantidade: ");
                    quantidadeProduto = leitor.nextInt();
                    valorTotal = valorTotal + (frango * quantidadeProduto);
                    System.out.println("Valor Total: " + valorTotal);
                    break;

                case 2:
                    System.out.println();
                    System.out.println("Açúcar Selecionado");
                    System.out.print("Quantidade: ");
                    quantidadeProduto = leitor.nextInt();
                    valorTotal = valorTotal + (arroz * quantidadeProduto);
                    System.out.println("Valor Total: " + valorTotal);
                    break;

                case 3:
                    System.out.println();
                    System.out.println("Biscoito Selecionado");
                    System.out.print("Quantidade: ");
                    quantidadeProduto = leitor.nextInt();
                    valorTotal = valorTotal + (biscoito * quantidadeProduto);
                    System.out.println("Valor Total: " + valorTotal);
                    break;

                case 4:
                    System.out.println();
                    System.out.println("Batata Palha Selecionado");
                    System.out.print("Quantidade: ");
                    quantidadeProduto = leitor.nextInt();
                    valorTotal = valorTotal + (batataPalha * quantidadeProduto);
                    System.out.println("Valor Total: " + valorTotal);
                    break;

                case 5:
                    System.out.println();
                    System.out.println("Ovo Selecionado");
                    System.out.print("Quantidade: ");
                    quantidadeProduto = leitor.nextInt();
                    valorTotal = valorTotal + (ovo * quantidadeProduto);
                    System.out.println("Valor Total: " + valorTotal);
                    break;

                case 6:
                    System.out.println();
                    System.out.println("Arroz Selecionado");
                    System.out.print("Quantidade: ");
                    quantidadeProduto = leitor.nextInt();
                    valorTotal = valorTotal + (arroz * quantidadeProduto);
                    System.out.println("Valor Total: " + valorTotal);
                    break;

            }
            valorPagar = valorTotal;
            System.out.println("");
            System.out.print("Opção: ");
            escolhaOpcao = leitor.nextInt();
        }

        System.out.println();
        System.out.println("Sistema Finalizado!");



    }
}
