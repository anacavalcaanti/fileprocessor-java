package com.exemplo.processadordearquivo.core.config;

import com.exemplo.processadordearquivo.adapters.arquivo.AdaptadorLeitorArquivoLocal;
import com.exemplo.processadordearquivo.adapters.memoria.AdaptadorRepositorioMemoria;
import com.exemplo.processadordearquivo.core.usecase.CasoUsoProcessarArquivo;
import com.exemplo.processadordearquivo.core.ports.PortaLeitorArquivo;
import com.exemplo.processadordearquivo.core.ports.PortaRepositorioLinha;

public class ConfiguracaoAplicacao {
    public PortaLeitorArquivo portaLeitorArquivo() {
        return new AdaptadorLeitorArquivoLocal();
    }

    public PortaRepositorioLinha portaRepositorioLinha() {
        return new AdaptadorRepositorioMemoria();
    }

    public CasoUsoProcessarArquivo casoUsoProcessarArquivo() {
        return new CasoUsoProcessarArquivo(portaLeitorArquivo(), portaRepositorioLinha());
    }
}
