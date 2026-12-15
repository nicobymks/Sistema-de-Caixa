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
        boolean escolhaParcelar = true;
        double valorPagarParcelado = 0;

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
        System.out.println();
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

                //Escolha do produto a kilo. Utilzando 'Strings'.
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
                    System.out.printf("Valor Total: %.2fR$%n", valorTotal);
                    break;

                case 2:
                    System.out.println();
                    System.out.println("Açúcar Selecionado");
                    System.out.print("Quantidade: ");
                    quantidadeProduto = leitor.nextInt();
                    valorTotal = valorTotal + (arroz * quantidadeProduto);
                    System.out.printf("Valor Total: %.2fR$%n", valorTotal);
                    break;

                case 3:
                    System.out.println();
                    System.out.println("Biscoito Selecionado");
                    System.out.print("Quantidade: ");
                    quantidadeProduto = leitor.nextInt();
                    valorTotal = valorTotal + (biscoito * quantidadeProduto);
                    System.out.printf("Valor Total: %.2fR$%n", valorTotal);
                    break;

                case 4:
                    System.out.println();
                    System.out.println("Batata Palha Selecionado");
                    System.out.print("Quantidade: ");
                    quantidadeProduto = leitor.nextInt();
                    valorTotal = valorTotal + (batataPalha * quantidadeProduto);
                    System.out.printf("Valor Total: %.2fR$%n", valorTotal);
                    break;

                case 5:
                    System.out.println();
                    System.out.println("Ovo Selecionado");
                    System.out.print("Quantidade: ");
                    quantidadeProduto = leitor.nextInt();
                    valorTotal = valorTotal + (ovo * quantidadeProduto);
                    System.out.printf("Valor Total: %.2fR$%n", valorTotal);
                    break;

                case 6:
                    System.out.println();
                    System.out.println("Arroz Selecionado");
                    System.out.print("Quantidade: ");
                    quantidadeProduto = leitor.nextInt();
                    valorTotal = valorTotal + (arroz * quantidadeProduto);
                    System.out.printf("Valor Total: %.2fR$%n", valorTotal);
                    break;

            }
            valorPagar = valorTotal;
            System.out.println();
            System.out.print("Opção: ");
            escolhaOpcao = leitor.nextInt();
        }

        //Sistema de Pagamento
        System.out.println();
        System.out.println("========================================");
        System.out.println("              Pagamento");
        System.out.println();
        System.out.println("Opções: " + System.lineSeparator()
                + "1 - PIX" + System.lineSeparator()
                + "2 - Debito" + System.lineSeparator()
                + "3 - Crédito");
        System.out.println("========================================");

        System.out.println();

        System.out.print("Possui SUPERMARKET PLUS: (true ou false) ");
        boolean planoPlus = leitor.nextBoolean();
        System.out.print("Escolha o método: ");
        int escolhaMetodoPagamento = leitor.nextInt();


        switch (escolhaMetodoPagamento){

            case 1:
                if (planoPlus){
                    valorDesconto = valorPagar * 0.05;
                    valorPagarDesconto = valorPagar - valorDesconto;
                    System.out.printf("Valor do desconto: %.2fR$%n", valorDesconto);
                    System.out.printf("Valor a pagar: %.2fR$%n", valorPagarDesconto);
                }else {
                    valorPagar = valorTotal;
                    System.out.printf("Valor a pagar: %.2fR$%n", valorPagar);
                }
                break;

            case 2:
                if (planoPlus){
                    valorDesconto = valorPagar * 0.05;
                    valorPagarDesconto = valorPagar - valorDesconto;
                    System.out.printf("Valor do desconto: %.2fR$%n", valorDesconto);
                    System.out.printf("Valor a pagar: %.2fR$%n", valorPagarDesconto);
                }else {
                    valorPagar = valorTotal;
                    System.out.printf("Valor a pagar: %.2fR$%n", valorPagar);
                }
                System.out.println();

                System.out.println("Debito Selecionado... ");
                System.out.println("Carregando...");

                System.out.println();

                System.out.println("Insira o cartão... ");
                System.out.println("Carregando...");
                System.out.print("Digite a senha: ");
                int senhaCartao = leitor.nextInt();

                while(senhaCartao != 1234){
                    System.out.println("Senha incorreta");
                    System.out.print("Digite novamente: ");
                    senhaCartao = leitor.nextInt();
                }

                System.out.println();
                System.out.println("Processando");
                System.out.println("Pagamento Realizado!");
                break;

            case 3:
                if (planoPlus){
                    valorDesconto = valorPagar * 0.05;
                    valorPagarDesconto = valorPagar - valorDesconto;
                    System.out.printf("Valor do desconto: %.2fR$%n", valorDesconto);
                    System.out.printf("Valor a pagar: %.2fR$%n", valorPagarDesconto);
                }else {
                    valorPagar = valorTotal;
                    System.out.printf("Valor a pagar: %.2fR$%n", valorPagar);
                }
                System.out.println();

                System.out.println("Crédito Selecionado... ");
                System.out.println("Carregando...");

                System.out.println();

                if (valorPagar >= 150 || valorPagarDesconto >= 150) {
                    System.out.print("Deseja parcelar: (true ou false) ");
                    escolhaParcelar = leitor.nextBoolean();
                }

                if(escolhaParcelar){
                    System.out.println("2x Vezes" + System.lineSeparator()
                            + "3x Vezes" + System.lineSeparator()
                            + "4x Vezes");
                    System.out.print("Escolha: ");
                    int numeroParcelas = leitor.nextInt();

                    switch (numeroParcelas){
                        case 2:
                            System.out.println("2x Vezes selecionado");
                            if (planoPlus){
                                valorPagarParcelado = valorPagarDesconto / 2;
                                System.out.printf("Valor parcelado: %.2fR$%n", valorPagarParcelado);
                            }else {
                                valorPagarParcelado = valorPagar / 2;
                                System.out.printf("Valor parcelado: %.2fR$%n", valorPagarParcelado);
                            }
                    }

                }

                System.out.println();

                System.out.println("Insira o cartão... ");
                System.out.println("Carregando...");
                System.out.print("Digite a senha: ");
                senhaCartao = leitor.nextInt();

                while(senhaCartao != 1234) {
                    System.out.println("Senha incorreta");
                    System.out.print("Digite novamente: ");
                    senhaCartao = leitor.nextInt();
                }

                System.out.println();
                System.out.println("Processando");
                System.out.println("Pagamento Realizado!");
                break;
        }




    }
}
