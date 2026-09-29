package br.edu.insper.desagil.pi.camelo;

import java.util.ArrayList;
import java.util.List;

public abstract class Organizador {
    private String nome;
    private Data referencia;
    private List<Tarefa> tarefas;

    public Organizador(String nome, Data referencia, List<Tarefa> tarefas) {
        this.nome = nome;
        this.referencia = referencia;
        this.tarefas = tarefas;
    }

    public String getNome() {
        return nome;
    }

    public Data getReferencia() {
        return referencia;
    }

    public boolean aceita(Tarefa tarefa) {
        return false;
    }

    public List<Tarefa> tarefasValidas() {
        List<Tarefa> validas = new ArrayList<>();
        for (Tarefa tarefa : tarefas) {
            if (tarefa.getFim() != null && aceita(tarefa)) {
                validas.add(tarefa);
            }
        }
        return validas;
    }

    public Tarefa proximaTarefa() {
        List<Tarefa> validas = tarefasValidas();
        Tarefa proxima = null;
        int fim = Integer.MAX_VALUE;

        for (Tarefa tarefa : validas) {
            if (tarefa.getFim().timestamp() <= fim) {
                fim = tarefa.getFim().timestamp();
                proxima = tarefa;
            }
        }
        return proxima;
    }
}
