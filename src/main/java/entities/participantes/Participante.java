package entities.participantes;

public abstract class Participante {
    protected String nome;
    protected Integer idade;
    protected String matricula;

    public Participante(String nome, Integer idade, String matricula) {
        this.nome = nome;
        setIdade(idade);
        this.matricula = matricula;
    }

    // Getters
    public String getNome() {
        return nome;
    }

    public Integer getIdade() {
        return idade;
    }

    public String getMatricula() {
        return matricula;
    }

    // Setters
    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setIdade(Integer idade) {
        if (idade < 14 || idade > 21) {
            throw new IllegalArgumentException("Idade invalida para o Hackaton: " + idade);
        }

        this.idade = idade;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    // to string
    @Override
    public String toString() {
        return "Nome: " + nome + " | Idade: " + idade + " | Matricula: " + matricula;
    }
}
