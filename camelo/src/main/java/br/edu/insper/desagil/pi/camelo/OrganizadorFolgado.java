package br.edu.insper.desagil.pi.camelo;

import java.util.List;

public class OrganizadorFolgado extends Organizador {
    public OrganizadorFolgado(Data referencia, List<Tarefa> tarefas) {
        super("Folgado", referencia, tarefas);
    }

    @Override
    public boolean aceita(Tarefa tarefa) {
        Data inicio = tarefa.getInicio();
        Data ref = getReferencia();
        if (inicio != null && inicio.timestamp() >= ref.timestamp()) {
            return true;
        } else {
            return false;
        }
    }
}
