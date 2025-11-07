package com.exemplo.processadordearquivo.core.usecase;

import com.exemplo.processadordearquivo.core.usecase.CasoUsoProcessarArquivo;
import com.exemplo.processadordearquivo.core.ports.PortaLeitorArquivo;
import com.exemplo.processadordearquivo.core.ports.PortaRepositorioLinha;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.stream.Stream;

import static org.mockito.Mockito.*;

class CasoUsoProcessarArquivoTest {
    private PortaLeitorArquivo leitor;
    private PortaRepositorioLinha repositorio;
    private CasoUsoProcessarArquivo caso;

    @BeforeEach
    void setup() {
        leitor = Mockito.mock(PortaLeitorArquivo.class);
        repositorio = Mockito.mock(PortaRepositorioLinha.class);
        caso = new CasoUsoProcessarArquivo(leitor, repositorio);
    }

    @Test
    void deveProcessarLinhasComSucesso() throws Exception {
        when(leitor.lerLinhas("data.txt")).thenReturn(Stream.of("linha 1", "linha 2"));
        caso.processar("data.txt", 2);
        verify(leitor, atLeastOnce()).lerLinhas("data.txt");
        verify(repositorio, atLeastOnce()).salvarTodas(anyList());
    }

    @Test
    void deveTratarExcecaoSemInterromper() throws Exception {
        when(leitor.lerLinhas("data.txt")).thenThrow(new RuntimeException("Erro")); 
        caso.processar("data.txt", 2);
        verify(repositorio, never()).salvarTodas(anyList());
    }
}
