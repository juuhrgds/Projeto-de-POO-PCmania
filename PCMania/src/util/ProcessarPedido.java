package util;

import modelo.Computador;   //Para finalizar o pedido é preciso pegar preço e dados dos PCs aí temos que ter acesso aos Gets e algumas funções da classe computador

public class ProcessarPedido {

    public static void enviarPedido(Computador[] computadores, int qtdComputadores) {

        System.out.println();
        System.out.println("==========================================");
        System.out.println("           PROCESSANDO PEDIDO...");
        System.out.println("==========================================");

        System.out.println("Pedido enviado...");
        System.out.println();

        // Lista os itens enviados
        System.out.println("Itens confirmados para entrega (" + qtdComputadores + " PC(s)):");
        for (int i = 0; i < qtdComputadores; i++) {
            // Acessamos os getters de cada Computador para exibir um resumo
            System.out.printf("  [%d] %-10s → R$ %.2f%n",
                    (i + 1),
                    computadores[i].getMarca(),
                    computadores[i].getPreco());
        }

        System.out.println("==========================================");
        System.out.println("  Pedido confirmado! Obrigado pela compra.");
        System.out.println("==========================================");
    }

}
