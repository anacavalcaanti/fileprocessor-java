package com.exemplo.processadordearquivo.core.ports;

import java.util.stream.Stream;

public interface PortaLeitorArquivo {
    Stream<String> lerLinhas(String caminhoArquivo) throws Exception;
}
