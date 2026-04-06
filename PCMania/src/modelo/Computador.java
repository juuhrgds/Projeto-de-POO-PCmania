package modelo;

public class Computador {

    private String marca;  // Fabricante
    private float  preco;  // Preço

    private HardwareBasico[] hardwares;  // os slots disponíveis
    private int qtdHardwares;            // quantos slots foram preenchidos

    private SistemaOperacional sistemaOperacional;

    private MemoriaUSB memoriaUSB;

    public Computador(String marca, float preco, SistemaOperacional so) {

        this.marca              = marca;
        this.preco              = preco;
        this.sistemaOperacional = so;

        this.hardwares    = new HardwareBasico[3];
        this.qtdHardwares = 0; // nenhum hardware adicionado ainda

        this.memoriaUSB = null;
    }

    public void addHardware(HardwareBasico hw) {

        if (qtdHardwares < hardwares.length) {
            hardwares[qtdHardwares] = hw; // coloca o hardware na posição atual
            qtdHardwares++;               // avança para a próxima posição livre
        }
    }

    public void addMemoriaUSB(MemoriaUSB musb) {
        this.memoriaUSB = musb;
    }

    public void mostraPCConfigs() {
        System.out.println("  Marca :  " + marca);
        System.out.printf ("  Preco :  R$ %.2f%n", preco); // %.2f = 2 casas decimais

        // ── Hardwares ──
        System.out.println("  Hardwares:");
        // Percorremos somente até qtdHardwares (posições preenchidas)
        // Se percorrermos até hardwares.length poderíamos pegar posições null
        for (int i = 0; i < qtdHardwares; i++) {
            // hardwares[i].getNome() → acessamos o getter do objeto dentro do array
            System.out.println("    [" + (i + 1) + "] "
                    + hardwares[i].getNome()
                    + " — Capacidade: " + hardwares[i].getCapacidade());
        }

        // ── Sistema Operacional ──
        // sistemaOperacional nunca é null (passado obrigatoriamente no construtor)
        System.out.println("  Sistema Operacional: "
                + sistemaOperacional.getNome()
                + " (" + sistemaOperacional.getTipo() + " bits)");

        // ── Memória USB (apenas se existir) ──
        // "!= null" verifica se o objeto foi criado (não é vazio)
        if (memoriaUSB != null) {
            System.out.println("  Acompanha: "
                    + memoriaUSB.getNome()
                    + " de " + memoriaUSB.getCapacidade() + " Gb");
        } else {
            System.out.println("  Acompanha: (nenhum acessório USB)");
        }
    }

    public float getPreco() {
        return this.preco;
    }
    public String getMarca() {
        return this.marca;
    }

}
