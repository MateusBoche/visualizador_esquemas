package com.example.assistencia.security;

import com.example.assistencia.service.UsuarioService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.session.SessionRegistry;
import org.springframework.security.core.session.SessionRegistryImpl;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.AuthenticationFailureHandler;
import org.springframework.security.web.session.HttpSessionEventPublisher;
import org.springframework.security.web.authentication.session.SessionAuthenticationException;


@Configuration
public class SecurityConfig {


    @Bean
    public BCryptPasswordEncoder passwordEncoder(){

        return new BCryptPasswordEncoder();

    }


    @Bean
    public SessionRegistry sessionRegistry(){

        return new SessionRegistryImpl();

    }



    @Bean
    public HttpSessionEventPublisher httpSessionEventPublisher(){

        return new HttpSessionEventPublisher();

    }



    @Bean
    public AuthenticationFailureHandler customFailureHandler(){

        return (request, response, exception) -> {


            if(exception instanceof SessionAuthenticationException){

                response.sendRedirect("/login?sessaoExpirada");

            } else {

                response.sendRedirect("/login?erro");

            }

        };

    }




    @Bean
    public AuthenticationProvider authenticationProvider(
            UsuarioService usuarioService,
            BCryptPasswordEncoder encoder
    ){


        DaoAuthenticationProvider provider =
                new DaoAuthenticationProvider(usuarioService);


        provider.setPasswordEncoder(encoder);


        return provider;

    }




    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http,
            AuthenticationProvider authenticationProvider
    ) throws Exception {



        http.authenticationProvider(authenticationProvider);



        http.authorizeHttpRequests(auth -> auth

                .requestMatchers("/login").permitAll()

                .anyRequest().authenticated()

        );




        http.formLogin(form -> form

                .loginPage("/login")

                .defaultSuccessUrl("/pdfs", true)

                .failureHandler(customFailureHandler())

                .permitAll()

        );




        http.logout(logout -> logout

                .logoutSuccessUrl("/login")

                .permitAll()

        );




        http.sessionManagement(session -> session

                .maximumSessions(1)

                .maxSessionsPreventsLogin(true)

                .sessionRegistry(sessionRegistry())

        );




        http.headers(headers ->

                headers.frameOptions(frameOptions ->

                        frameOptions.sameOrigin()

                )

        );



        return http.build();

    }

}