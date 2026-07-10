package entities;

import entities.participantes.Participante;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public final class RelatorioProcessamento {
    private Integer quantidadeAprovados= null;
    private Integer quantidadeRejeitados= null;
    private String status;

    // Getters
    public Integer getQuantidadeAprovados() {
        return quantidadeAprovados;
    }

    public Integer getQuantidadeRejeitados() {
        return quantidadeRejeitados;
    }

    public String getStatus() {
        return status;
    }

    // Setters
    public void setQuantidadeAprovados(Integer quantidadeAprovados) {
        this.quantidadeAprovados = quantidadeAprovados;
    }

    public void setQuantidadeRejeitados(Integer quantidadeRejeitados) {
        this.quantidadeRejeitados = quantidadeRejeitados;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    // Cria o relatório dos participantes aprovados
    public boolean criarAprovados(ArrayList<Participante> participantes) {
        boolean criado = false;

        try (BufferedWriter bw = new BufferedWriter(new FileWriter("inscricoes/aprovados_hackaton.txt"))) {
            for (Participante participante : participantes) {
                bw.write(participante.toString());
                bw.newLine();
            }
            criado = true;
        } catch (IOException e) {
            e.printStackTrace();
        }

        return criado;
    }

    // Cria o relatório dos participantes pendentes (erros)
    public boolean criarPendencias(ArrayList<String> pendencias) {
        boolean criado = false;

        try (BufferedWriter bw = new BufferedWriter(new FileWriter("inscricoes/pendencias_inscricao.txt"))) {
            for (String pendencia : pendencias) {
                bw.write(pendencia);
                bw.newLine();
            }
            criado = true;
        } catch (IOException e) {
            e.printStackTrace();
        }

        return criado;
    }

    // Executa os métodos de criação de arquivos, verifica e cria o relatório geral
    public void criarRelatorio(ArrayList<Participante> participantes, ArrayList<String> pendencias) {
        boolean aprovados = criarAprovados(participantes);
        boolean rejeitados = criarPendencias(pendencias);

        // Caso ambos os arquivos sejam criadas com sucesso
        if (aprovados && rejeitados) {
            quantidadeAprovados = participantes.size();
            quantidadeRejeitados = pendencias.size();
            status = "2 listas processadas com sucesso";

        }
        // Caso apenas o arquivo de pendências seja criado
        else if (!aprovados && rejeitados) {
            quantidadeRejeitados = pendencias.size();
            status = "Erro ao processar lista de aprovados";
        }
        // Caso apenas o arquivo de aprovados seja criado
        else if (!rejeitados && aprovados) {
            quantidadeAprovados = participantes.size();
            status = "Erro ao processar lista de pendências";
        }
        // Caso nenhuma lista seja criada
        else {
            status = "Erro ao processar as 2 listas";
        }
    }

    // toString
    @Override
    public String toString() {
        return "Aprovados: " + quantidadeAprovados +
                "\n Rejeitados: " + quantidadeRejeitados +
                "\n Status: " + status;
    }
}
