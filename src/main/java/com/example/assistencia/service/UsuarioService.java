package com.example.assistencia.service;

import com.example.assistencia.model.Usuario;
import com.example.assistencia.repository.UsuarioRepository;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;


@Service
public class UsuarioService implements UserDetailsService {


    private final UsuarioRepository repository;


    public UsuarioService(UsuarioRepository repository) {
        this.repository = repository;
    }


    @Override
    public UserDetails loadUserByUsername(String login)
            throws UsernameNotFoundException {


        Usuario usuario = repository.findByLogin(login)
                .orElseThrow(() ->
                        new UsernameNotFoundException("Usuário não encontrado")
                );


        // TESTE TEMPORÁRIO
        System.out.println("=================================");
        System.out.println("USUÁRIO ENCONTRADO: " + usuario.getLogin());
        System.out.println("SENHA NO BANCO: " + usuario.getSenha());
        System.out.println("TAMANHO DA SENHA: " + usuario.getSenha().length());
        System.out.println("=================================");


        System.out.println("==============================");
        System.out.println("LOGIN RECEBIDO: " + login);
        System.out.println("HASH ENTREGUE AO SPRING: " + usuario.getSenha());
        System.out.println("==============================");


        return User.builder()
                .username(usuario.getLogin())
                .password(usuario.getSenha())
                .roles("USER")
                .disabled(!usuario.getAtivo())
                .build();
}}