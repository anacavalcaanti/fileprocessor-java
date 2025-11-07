package com.exemplo.processadordearquivo;

import com.exemplo.processadordearquivo.core.usecase.CasoUsoProcessarArquivo;
import com.exemplo.processadordearquivo.core.config.ConfiguracaoAplicacao;

public class Main {
    public static void main(String[] args) throws Exception {
        ConfiguracaoAplicacao config = new ConfiguracaoAplicacao();
        CasoUsoProcessarArquivo caso = config.casoUsoProcessarArquivo();

        String arquivo = (args.length > 0) ? args[0] : "data.txt";
        int threads = 5;
        caso.processar(arquivo, threads);
    }
}
