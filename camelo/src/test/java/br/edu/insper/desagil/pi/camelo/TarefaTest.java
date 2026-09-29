package br.edu.insper.desagil.pi.camelo;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class TarefaTest {

    @Test
    void constroi() {
        Tarefa tarefa = new Tarefa("Agendar Consulta");
        assertEquals("Agendar Consulta", tarefa.getTitulo());
        assertNull(tarefa.getInicio());
        assertNull(tarefa.getFim());
        assertEquals(0,tarefa.getTags().size());
    }

    @Test
    void mudaTitulo() {
        Tarefa tarefa = new Tarefa("Academia");
        tarefa.setTitulo("Musculação");
        assertEquals("Musculação", tarefa.getTitulo());
    }

    @Test
    void naoAgenda() {
        Data inicio = mock(Data.class);
        when(inicio.timestamp()).thenReturn(100);
        Data fim = mock(Data.class);
        when(fim.timestamp()).thenReturn(0);

        Tarefa tarefa = new Tarefa("Ibira");
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () ->
                tarefa.agenda(inicio, fim)
        );
        assertEquals("Problema no Agendamento!",e.getMessage());
    }

    @Test
    void agenda() {
        Data inicio = mock(Data.class);
        when(inicio.timestamp()).thenReturn(0);
        Data fim = mock(Data.class);
        when(fim.timestamp()).thenReturn(100);

        Tarefa tarefa = new Tarefa("Aula Manhã");
        tarefa.agenda(inicio, fim);

        assertEquals(inicio, tarefa.getInicio());
        assertEquals(fim, tarefa.getFim());
    }

    @Test
    void tags() {
        Tarefa tarefa = new Tarefa("Aula Noite");
        tarefa.adiciona("a");
        tarefa.adiciona("b");
        tarefa.adiciona("c");

        tarefa.remove(1);

        assertEquals(List.of("a","c"), tarefa.getTags());
    }
}
