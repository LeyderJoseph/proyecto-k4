package com.k4.proyecto_k4.config;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@RequiredArgsConstructor
public class SecurityConfig {
    private final JwtFilter jwtFilter;




    
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        return http



                //Desactivamos el CSRF porque la API rest va a trabajar no con sesiones ni formularios sino con JWT
                .csrf(csrf -> csrf.disable())
                //Le decimos aa spring que no quiero sesiones.
                //cada request debe venir de forma autencitcada usando el propio Json web token o JWT
                .sessionManagement(session ->
                        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                )
                //Si todas los endpoints se enccuentran protegidos entonces con cual me logeo?
                //aqui vamos a desproteger o configurar para que me permita entrar a ciertas api sin necesidad de auth
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/auth/login").permitAll()
                        .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()
                        .anyRequest().authenticated())
                .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class)
                .build();
    }
}