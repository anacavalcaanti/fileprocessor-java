package com.exemplo.processadordearquivo.core.usecase;

import com.exemplo.processadordearquivo.core.dominio.LinhaArquivo;
import com.exemplo.processadordearquivo.core.ports.PortaLeitorArquivo;
import com.exemplo.processadordearquivo.core.ports.PortaRepositorioLinha;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class CasoUsoProcessarArquivo {
    private final PortaLeitorArquivo leitor;
    private final PortaRepositorioLinha repositorio;

    public CasoUsoProcessarArquivo(PortaLeitorArquivo leitor, PortaRepositorioLinha repositorio) {
        this.leitor = leitor;
        this.repositorio = repositorio;
    }

    public void processar(String caminho, int threads) throws Exception {
        ExecutorService executor = Executors.newFixedThreadPool(threads);
        for (int i = 0; i < threads; i++) {
            executor.submit(() -> {
                try {
                    List<LinhaArquivo> linhas = leitor.lerLinhas(caminho)
                            .map(LinhaArquivo::new)
                            .toList();
                    repositorio.salvarTodas(linhas);
                } catch (Exception e) {
                    System.err.println("Erro ao processar arquivo: " + e.getMessage());
                }
            });
        }
        executor.shutdown();
        while (!executor.isTerminated()) {
            try {
                Thread.sleep(100);
            } catch (InterruptedException ie) {
                Thread.currentThread().interrupt();
                break;
            }
        }
        System.out.println("Total de linhas processadas: " + repositorio.contar());
    }
}
