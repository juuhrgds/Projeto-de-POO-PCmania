package modelo;

public class HardwareBasico {

    private String nome;       // Nome da peça
    private float  capacidade; // Capacidade

    public HardwareBasico(String nome, float capacidade) {
        this.nome       = nome;
        this.capacidade = capacidade;
    }

    public String getNome() {
        return this.nome;
    }
    public float getCapacidade() {
        return this.capacidade;
    }

}
