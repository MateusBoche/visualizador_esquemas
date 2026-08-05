package com.example.assistencia.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.File;
import java.util.Arrays;
import java.util.List;

@Service
public class PdfService {


    @Value("${pasta.pdfs}")
    private String caminho;


    public List<File> listarPDFs() {

        File pasta = new File(caminho);

        if (!pasta.exists()) {
            throw new RuntimeException("Pasta não encontrada: " + caminho);
        }


        return Arrays.stream(pasta.listFiles())
                .filter(arquivo -> arquivo.getName().toLowerCase().endsWith(".pdf"))
                .toList();
    }
}