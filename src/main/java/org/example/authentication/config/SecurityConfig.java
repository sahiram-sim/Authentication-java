package org.example.authentication.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/**").permitAll() // Here I'm permiting all the endPoints
                // .requestMatchers("/auth/signup", "/auth/login", "/auth/validate",
                // "/user/profile").permitAll()
                // .anyRequest().authenticated()
                )
                .httpBasic(Customizer.withDefaults());
        // .httpBasic().disable();

        return http.build();
    }
}
