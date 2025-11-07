package com.exemplo.processadordearquivo.adapters.memoria;

import com.exemplo.processadordearquivo.core.dominio.LinhaArquivo;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class AdaptadorRepositorioMemoriaTest {
    @Test
    void deveSalvarELer() {
        AdaptadorRepositorioMemoria repo = new AdaptadorRepositorioMemoria();
        repo.salvarTodas(List.of(new LinhaArquivo("abc"), new LinhaArquivo("def")));
        assertEquals(2, repo.contar());
    }

    @Test
    void threadSafetyBasico() throws InterruptedException {
        AdaptadorRepositorioMemoria repo = new AdaptadorRepositorioMemoria();
        Thread t1 = new Thread(() -> repo.salvarTodas(List.of(new LinhaArquivo("x"))));
        Thread t2 = new Thread(() -> repo.salvarTodas(List.of(new LinhaArquivo("y"))));
        t1.start(); t2.start();
        t1.join(); t2.join();
        assertEquals(2, repo.contar());
    }
}
