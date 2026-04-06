package modelo;

public class MemoriaUSB {

    private String nome;      // Ex: "Pen-drive", "HD Externo"
    private int    capacidade; // Capacidade

    public MemoriaUSB(String nome, int capacidade) {
        this.nome       = nome;
        this.capacidade = capacidade;
    }

    public String getNome() {
        return this.nome;
    }
    public int getCapacidade() {
        return this.capacidade;
    }

}
