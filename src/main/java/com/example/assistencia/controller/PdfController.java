package com.example.assistencia.controller;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.io.File;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.web.bind.annotation.PathVariable;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.nio.file.Files;

@Controller
public class PdfController {

    @Value("${pasta.pdfs}")
    private String pasta;


    @GetMapping("/pdfs")
    public String listar(Model model){

        Authentication authentication =
                SecurityContextHolder
                        .getContext()
                        .getAuthentication();


        String usuario = authentication.getName();


        model.addAttribute("usuario", usuario);


        File diretorio = new File(pasta);


        File[] arquivos = diretorio.listFiles(
                arquivo -> arquivo.getName()
                        .toLowerCase()
                        .endsWith(".pdf")
        );


        if(arquivos != null){

            List<String> nomes = Arrays.stream(arquivos)
                    .map(File::getName)
                    .collect(Collectors.toList());

            model.addAttribute("arquivos", nomes);

        }


        return "pdfs";
    }

    @GetMapping("/pdfs/abrir")
    public String abrir(
            String arquivo,
            Model model
    ){

        Authentication authentication =
                SecurityContextHolder
                        .getContext()
                        .getAuthentication();

        String usuario = authentication.getName();

        System.out.println("USUARIO NO VISUALIZADOR: " + usuario);

        model.addAttribute("usuario", usuario);
        model.addAttribute("arquivo", arquivo);

        return "visualizador";
    }


    @GetMapping("/visualizar/{arquivo:.+}")
    public void visualizar(
            @PathVariable String arquivo,
            HttpServletResponse response
    ) throws IOException {


        File pdf = new File(pasta, arquivo);


        if (!pdf.exists()) {

            response.setStatus(HttpServletResponse.SC_NOT_FOUND);
            return;

        }


        response.setContentType("application/pdf");

        response.setHeader(
                "Content-Disposition",
                "inline; filename=\"" + pdf.getName() + "\""
        );


        Files.copy(
                pdf.toPath(),
                response.getOutputStream()
        );

    }

}