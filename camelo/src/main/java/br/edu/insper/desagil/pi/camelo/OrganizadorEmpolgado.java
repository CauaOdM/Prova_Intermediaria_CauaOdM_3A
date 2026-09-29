package br.edu.insper.desagil.pi.camelo;

import java.util.List;

public class OrganizadorEmpolgado extends Organizador{
    public OrganizadorEmpolgado(Data referencia, List<Tarefa> tarefas) {
        super("Empolgado", referencia, tarefas);
    }

    @Override
    public boolean aceita(Tarefa tarefa) {
        return true;
    }
}
