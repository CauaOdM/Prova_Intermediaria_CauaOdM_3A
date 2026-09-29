package br.edu.insper.desagil.pi.camelo;


import org.junit.jupiter.api.Test;


import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class OrganizadorTest {

    @Test
    void folgado() {
        Data ref = mock(Data.class);
        when(ref.timestamp()).thenReturn(20);

        List<Tarefa> tarefas = new ArrayList<>();

        Tarefa t1 = mock(Tarefa.class);
        when(t1.getInicio()).thenReturn(null);
        when(t1.getFim()).thenReturn(null);
        tarefas.add(t1);

        Tarefa t2 = mock(Tarefa.class);
        when(t1.getInicio().timestamp()).thenReturn(10);
        when(t1.getFim()).thenReturn(null);
        tarefas.add(t2);

        Tarefa t3 = mock(Tarefa.class);
        when(t3.getInicio().timestamp()).thenReturn(null);
        when(t3.getFim().timestamp()).thenReturn(10);
        tarefas.add(t3);

        Tarefa t4 = mock(Tarefa.class);
        when(t4.getInicio().timestamp()).thenReturn(10);
        when(t4.getFim().timestamp()).thenReturn(20);
        tarefas.add(t4);

        Tarefa t5 = mock(Tarefa.class);
        when(t5.getInicio().timestamp()).thenReturn(20);
        when(t5.getFim().timestamp()).thenReturn(30);
        tarefas.add(t5);

        Tarefa t6 = mock(Tarefa.class);
        when(t6.getInicio().timestamp()).thenReturn(30);
        when(t6.getFim().timestamp()).thenReturn(40);
        tarefas.add(t6);

        OrganizadorFolgado folgado = new OrganizadorFolgado(ref, tarefas);
        Tarefa proxima = folgado.proximaTarefa();
        assertEquals(30, proxima.getFim().timestamp());
    }

    @Test
    void empolgado() {
        Data ref = mock(Data.class);
        when(ref.timestamp()).thenReturn(20);

        List<Tarefa> tarefas = new ArrayList<>();

        Tarefa t1 = mock(Tarefa.class);
        when(t1.getInicio()).thenReturn(null);
        when(t1.getFim()).thenReturn(null);
        tarefas.add(t1);

        Tarefa t2 = mock(Tarefa.class);
        when(t1.getInicio().timestamp()).thenReturn(10);
        when(t1.getFim()).thenReturn(null);
        tarefas.add(t2);

        Tarefa t3 = mock(Tarefa.class);
        when(t3.getInicio().timestamp()).thenReturn(null);
        when(t3.getFim().timestamp()).thenReturn(10);
        tarefas.add(t3);

        Tarefa t4 = mock(Tarefa.class);
        when(t4.getInicio().timestamp()).thenReturn(10);
        when(t4.getFim().timestamp()).thenReturn(20);
        tarefas.add(t4);

        Tarefa t5 = mock(Tarefa.class);
        when(t5.getInicio().timestamp()).thenReturn(20);
        when(t5.getFim().timestamp()).thenReturn(30);
        tarefas.add(t5);

        Tarefa t6 = mock(Tarefa.class);
        when(t6.getInicio().timestamp()).thenReturn(30);
        when(t6.getFim().timestamp()).thenReturn(40);
        tarefas.add(t6);

        OrganizadorEmpolgado empolgado = new OrganizadorEmpolgado(ref, tarefas);
        Tarefa proxima = empolgado.proximaTarefa();
        assertEquals(10, proxima.getFim().timestamp());
    }
}
