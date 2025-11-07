package com.exemplo.processadordearquivo.adapters.memoria;

import com.exemplo.processadordearquivo.core.dominio.LinhaArquivo;
import com.exemplo.processadordearquivo.core.ports.PortaRepositorioLinha;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class AdaptadorRepositorioMemoria implements PortaRepositorioLinha {
    private final List<LinhaArquivo> armazenamento = new CopyOnWriteArrayList<>();

    @Override
    public void salvarTodas(List<LinhaArquivo> linhas) {
        armazenamento.addAll(linhas);
    }

    @Override
    public int contar() {
        return armazenamento.size();
    }
}
