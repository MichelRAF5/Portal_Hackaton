package portalHackaton;

import entities.participantes.Desenvolvedor;
import entities.participantes.Designer;
import entities.participantes.Participante;
import entities.RelatorioProcessamento;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

@RestController
public class HackatonController {

    /* Processa o txt de dados brutos, cria um txt de aprovados e um de pendências e retorna um relatório geral
    - "pendencias.txt" contem os erros
    - "aprovados.txt" contem as inscrições que não retornam nenhum erro
    - relatório retorna a quantidade de pendências e aprovações e o status */
    @PostMapping("/hackaton/processar") // url: http://localhost:8080/hackaton/processar
    public RelatorioProcessamento processarInscricoes() {
        RelatorioProcessamento relatorio = new RelatorioProcessamento();
        ArrayList<Participante> aprovados = new ArrayList<>();
        ArrayList<String> pendencias = new ArrayList<>();

        try (BufferedReader br= new BufferedReader(new FileReader("inscricoes/inscricoes_brutas.txt"))) {
            String line; // Armazena a linha que está sendo lida

            while ((line = br.readLine()) != null) {
                String[] vectLine = line.split(";");

                try {
                    Integer idade = Integer.parseInt(vectLine[2]); // Converte a idade em Integer para atender ao requisito do construtor

                    if (vectLine[0].equalsIgnoreCase("DEV")) {
                        aprovados.add(new Desenvolvedor(vectLine[1], idade, vectLine[3], vectLine[4]));
                    }
                    else if (vectLine[0].equalsIgnoreCase("DESIGN")) {
                        aprovados.add(new Designer(vectLine[1], idade, vectLine[3], vectLine[4]));
                    }
                    else
                        pendencias.add(line);

                }
                catch (Exception e) {
                    pendencias.add(line);
                }
            }

            relatorio.criarRelatorio(aprovados, pendencias);
        }
        catch (IOException e) {
            relatorio.setStatus(e.getMessage());
        }

        return relatorio;
    }

    // Executa o método de processamento e exibe os aprovados
    @GetMapping("/hackaton/aprovados") // url: http://localhost:8080/hackaton/aprovados
    public String exibirAprovados() {
        processarInscricoes();
        StringBuilder retorno = new StringBuilder();

        try (BufferedReader br= new BufferedReader(new FileReader("inscricoes/aprovados_hackaton.txt"))) {
            String line;

            while ((line = br.readLine()) != null) {
                retorno.append(line).append("<br>");
            }
        }
        catch (Exception e) {
            retorno.append("Não foi possivel exibir os aprovados.");
        }

        return retorno.toString();
    }
}
