package modelo;

public class Cliente {

    private static final int CAPACIDADE_MAX = 10;   // máximo de PCs que um cliente pode comprar

    private String nome;    // Nome do cliente
    private String cpf;     // CPF do cliente

    // Carrinho de compras:
    private Computador[] computadores;  // PCs comprados
    private int qtdComputadores;        // quantos PCs foram colocados no carrinho

    public Cliente(String nome, String cpf) {
        this.nome = nome;
        this.cpf  = cpf;

        this.computadores    = new Computador[CAPACIDADE_MAX];  //pode no máximo 10 pcs por cliente
        this.qtdComputadores = 0; // carrinho vazio
    }

    public void adicionarComputador(Computador pc) {
        if (qtdComputadores < CAPACIDADE_MAX) {
            computadores[qtdComputadores] = pc; // adiciona no próximo slot vazio
            qtdComputadores++;                  // incrementa o contador
        } else {
            // Encapsulamento em ação: o próprio objeto gerencia seu estado
            System.out.println("Limite de " + CAPACIDADE_MAX + " compras atingido!");
        }
    }

    public float calculaTotalCompra() {
        float total = 0; // começa em zero

        // Percorremos do índice 0 até qtdComputadores - 1
        for (int i = 0; i < qtdComputadores; i++) {
            total += computadores[i].getPreco(); // "+=" é o mesmo que: total = total + computadores[i].getPreco();
        }

        return total; // devolve o valor calculado
    }

    public void mostrarResumo() {
        System.out.println("==========================================");
        System.out.println("           RESUMO DA COMPRA              ");
        System.out.println("==========================================");
        System.out.println("Cliente : " + nome);
        System.out.println("CPF     : " + cpf);
        System.out.println("==========================================");

        if (qtdComputadores == 0) {
            System.out.println("Nenhum computador comprado.");
        } else {
            System.out.println("Computadores adquiridos:");
            System.out.println();

            // Para cada computador no carrinho, pedimos que ele se apresente
            // Cada Computador sabe como mostrar suas próprias configurações
            for (int i = 0; i < qtdComputadores; i++) {
                System.out.println("  [Computador " + (i + 1) + "]");
                computadores[i].mostraPCConfigs();  //Puxa a função da classe do PC que faz a apresentação da Configuração dele
                System.out.println();
            }
        }

        System.out.println("==========================================");
        System.out.printf("TOTAL DA COMPRA: R$ %.2f%n", calculaTotalCompra());
        System.out.println("==========================================");
    }

    public Computador[] getComputadores() {
        return this.computadores;
    }
    public int getQtdComputadores() { return this.qtdComputadores; }

}
