package com.exemplo.processadordearquivo.adapters.arquivo;

import org.junit.jupiter.api.Test;

import java.io.FileWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.*;

class AdaptadorLeitorArquivoLocalTest {
    @Test
    void deveLerLinhasDoArquivo() throws Exception {
        Path temp = Files.createTempFile("test", ".txt");
        try (FileWriter fw = new FileWriter(temp.toFile())) {
            fw.write("linha 1\nlinha 2\n");
        }
        AdaptadorLeitorArquivoLocal adapter = new AdaptadorLeitorArquivoLocal();
        List<String> linhas = adapter.lerLinhas(temp.toString()).collect(Collectors.toList());
        assertEquals(2, linhas.size());
        assertEquals("linha 1", linhas.get(0));
    }
}
