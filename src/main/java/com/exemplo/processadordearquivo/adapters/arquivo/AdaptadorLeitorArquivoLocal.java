package com.exemplo.processadordearquivo.adapters.arquivo;

import com.exemplo.processadordearquivo.core.ports.PortaLeitorArquivo;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.stream.Stream;

public class AdaptadorLeitorArquivoLocal implements PortaLeitorArquivo {
    @Override
    public Stream<String> lerLinhas(String caminhoArquivo) throws Exception {
        BufferedReader reader = new BufferedReader(new FileReader(caminhoArquivo));
        return reader.lines().onClose(() -> {
            try { reader.close(); } catch (Exception ignored) {}
        });
    }
}
