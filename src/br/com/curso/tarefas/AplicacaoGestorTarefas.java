package br.com.curso.tarefas;

import br.com.curso.tarefas.dominio.GestorTarefas;
import br.com.curso.tarefas.dominio.Responsavel;
import br.com.curso.tarefas.dominio.Tarefa;
import br.com.curso.tarefas.dominio.TarefaComum;
import br.com.curso.tarefas.dominio.TarefaUrgente;

import java.math.BigDecimal;
import java.time.LocalDate;

public class AplicacaoGestorTarefas {

    public static void main(String[] args) {

        Responsavel responsavel = new Responsavel();
        responsavel.cadastrar("F12345", "Marina Souza");

        GestorTarefas gestor = new GestorTarefas();

        Tarefa tarefaImplementarTela = new TarefaComum();
        Tarefa tarefaRevisarRequisitos = new TarefaComum();
        Tarefa tarefaValidarAplicacao = new TarefaUrgente();

        gestor.adicionarTarefa(tarefaImplementarTela);
        gestor.adicionarTarefa(tarefaRevisarRequisitos);
        gestor.adicionarTarefa(tarefaValidarAplicacao);

        tarefaImplementarTela.cadastrar(
                "T002",
                "Implementar Tela Inicial",
                "Criar a tela principal do sistema",
                5,
                LocalDate.of(2026, 12, 31),
                new BigDecimal("1000.00"),
                responsavel);

        tarefaImplementarTela.iniciar();

        while (!tarefaImplementarTela.estaConcluida()) {

            tarefaImplementarTela.registrarHoraTrabalhada();

            System.out.println(
                    tarefaImplementarTela.obterTitulo()
                            + ": "
                            + tarefaImplementarTela.obterHorasRealizadas()
                            + " hora(s)");
        }

        System.out.println("Tarefa concluída!");

        String operacao = "CONSULTAR";

        switch (operacao) {

            case "INICIAR":
                System.out.println("Operação escolhida: iniciar tarefa.");
                break;

            case "CONCLUIR":
                System.out.println("Operação escolhida: concluir tarefa.");
                break;

            case "CONSULTAR":
                System.out.println("Operação escolhida: consultar tarefa.");
                break;

            default:
                System.out.println("Operação desconhecida.");
        }

        System.out.println(
                "Tarefas pendentes: "
                        + gestor.contarPendentes());

        System.out.println("=== GESTOR DE TAREFAS ===");
        System.out.println("Modelo orientado a objetos inicializado.");
        System.out.println();

        System.out.println("Objetos criados:");
        System.out.println("- um responsável");
        System.out.println("- tarefa: revisar requisitos");
        System.out.println("- tarefa: implementar a tela inicial");
        System.out.println("- tarefa: validar a aplicação");
        System.out.println();

        System.out.println(
                "As três tarefas são objetos distintos da classe Tarefa.");
        System.out.println(
                "Responsável: " + responsavel.obterNome());
        System.out.println(
                "Matrícula: " + responsavel.obterMatricula());
        System.out.println(
                "Ativo: " + responsavel.estaAtivo());

        tarefaRevisarRequisitos.cadastrar(
                "TAR-001",
                "Revisar requisitos",
                "Conferir os requisitos do projeto",
                3,
                LocalDate.of(2026, 10, 10),
                new BigDecimal("150.00"),
                responsavel);

        tarefaImplementarTela.cadastrar(
                "TAR-002",
                "Implementar a tela inicial",
                "Criar a estrutura visual inicial",
                2,
                LocalDate.of(2026, 10, 12),
                new BigDecimal("300.00"),
                responsavel);

        tarefaValidarAplicacao.cadastrar(
                "TAR-003",
                "Validar a aplicação",
                "Executar os testes previstos",
                1,
                LocalDate.of(2026, 10, 13),
                new BigDecimal("80.00"),
                responsavel);

        // restante do código permanece igual...
    }
}