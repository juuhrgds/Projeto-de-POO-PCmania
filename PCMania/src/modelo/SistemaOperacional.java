package modelo;

public class SistemaOperacional {

    private String nome; // Nome do SO
    private int    tipo; // Arquitetura em bits(aqui so foi usado o 64x)

    public SistemaOperacional(String nome, int tipo) {
        this.nome = nome;
        this.tipo = tipo;
    }

    public String getNome() {
        return this.nome;
    }
    public int getTipo() {
        return this.tipo;
    }

}
