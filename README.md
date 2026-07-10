# Portal de Hackaton

Este sistema foi desenvolvido como uma atividade acadêmica para a unidade curricular **Desenvolvimento de Sistemas**.

## 1- Execução

* Compile e execute a classe `src/main/java/portalHackaton/PortalHackatonApplication.java`.
* A aplicação subirá no endereço padrão: http://localhost:8080.

## 2- Exibição do relatório

* A lista de inscrições brutas (com linhas válidas e inválidas) está em `inscricoes/inscricoes_brutas.txt`.
* Para verificar o relatório (json) gerado pela api consulte http://localhost:8080/hackaton/processar no postman

## 3- Exibição de aprovados

* Para verificar a exibição da lista de participantes aprovados acesse http://localhost:8080/hackaton/aprovados

## 4- Arquivos gerados

* O método de relatório gera dois arquivos de log na pasta local:
<br>Aprovados: `inscricoes/aprovados_hackaton.txt`
<br>Pendências: `inscricoes/pendencias_inscricao.txt`