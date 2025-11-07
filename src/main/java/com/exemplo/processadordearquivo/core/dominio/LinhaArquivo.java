package com.exemplo.processadordearquivo.core.dominio;

public class LinhaArquivo {
    private final String conteudo;

    public LinhaArquivo(String conteudo) {
        this.conteudo = conteudo == null ? "" : conteudo.toUpperCase();
    }

    public String getConteudo() {
        return conteudo;
    }
}
