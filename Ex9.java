// Gustavo Pereira da Silva
import java.util.Scanner;

public class Ex9 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        int codigo;
        int quantidade;
        double preco = 0;
        double total = 0; 
        int contador = 0; 

        System.out.println("========== CARDÁPIO ==========");
        System.out.println("100 - Cachorro Quente   R$ 1,20");
        System.out.println("101 - Bauru Simples     R$ 1,30");
        System.out.println("102 - Bauru com Ovo     R$ 1,50");
        System.out.println("103 - Hambúrguer        R$ 1,20");
        System.out.println("104 - Cheeseburguer     R$ 1,30");
        System.out.println("105 - Refrigerante      R$ 1,00");
        System.out.println("Digite 0 para encerrar o pedido.");
        System.out.println("==============================");

        while (true) {
            
            do {
                System.out.print("\nDigite o código do produto (ou 0 para sair): ");
                codigo = leitor.nextInt();

                if (codigo == 0) {
                    break; 
                }

                if (codigo < 100 || codigo > 105) {
                    System.out.println("Código inválido! Tente novamente.");
                }

            } while (codigo < 100 || codigo > 105);

            if (codigo == 0) {
                break; 
            }

            
            System.out.print("Digite a quantidade: ");
            quantidade = leitor.nextInt();

            
            switch (codigo) {
                case 100:
                    preco = 1.20;
                    break;
                case 101:
                    preco = 1.30;
                    break;
                case 102:
                    preco = 1.50;
                    break;
                case 103:
                    preco = 1.20;
                    break;
                case 104:
                    preco = 1.30;
                    break;
                case 105:
                    preco = 1.00;
                    break;
            }

            double subtotal = preco * quantidade;
            total += subtotal; 
            contador += quantidade; 

            System.out.printf("Subtotal do item: R$ %.2f%n", subtotal);
        }

        System.out.println("\n===== RESUMO DO PEDIDO =====");
        System.out.printf("Total de itens pedidos: %d%n", contador);
        System.out.printf("Total a pagar: R$ %.2f%n", total);

        leitor.close();
    }
}
