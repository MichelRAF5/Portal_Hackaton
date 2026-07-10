package entities.participantes;

public final class Desenvolvedor extends Participante {
    private String linguagemFavorita;

    public Desenvolvedor(String nome, Integer idade, String matricula, String linguagemFavorita) {
        super(nome, idade, matricula);
        this.linguagemFavorita = linguagemFavorita;
    }

    public String getLinguagemFavorita() {
        return linguagemFavorita;
    }

    public void setLinguagemFavorita(String linguagemFavorita) {
        this.linguagemFavorita = linguagemFavorita;
    }

    @Override
    public String toString() {
        return super.toString() + " | Linguagem favorita: " + linguagemFavorita;
    }
}
