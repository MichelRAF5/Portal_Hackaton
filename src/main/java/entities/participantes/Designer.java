package entities.participantes;

public final class Designer extends Participante {
    private String ferramentaVisual;

    public Designer(String nome, Integer idade, String matricula, String ferramentaVisual) {
        super(nome, idade, matricula);
        this.ferramentaVisual = ferramentaVisual;
    }

    public String getFerramentaVisual() {
        return ferramentaVisual;
    }

    public void setFerramentaVisual(String ferramentaVisual) {
        this.ferramentaVisual = ferramentaVisual;
    }

    @Override
    public String toString() {
        return super.toString() + " | Ferramenta visual: " + ferramentaVisual;
    }
}
