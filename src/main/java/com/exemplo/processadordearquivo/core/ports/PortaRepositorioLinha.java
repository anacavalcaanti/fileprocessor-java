package com.exemplo.processadordearquivo.core.ports;

import com.exemplo.processadordearquivo.core.dominio.LinhaArquivo;
import java.util.List;

public interface PortaRepositorioLinha {
    void salvarTodas(List<LinhaArquivo> linhas);
    int contar();
}
