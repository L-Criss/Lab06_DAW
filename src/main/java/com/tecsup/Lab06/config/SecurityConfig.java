package com.tecsup.Lab06.config;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        http
                .csrf(csrf -> csrf.disable())

                .authorizeHttpRequests(auth -> auth

                        .requestMatchers("/public/**")
                        .permitAll()

                        .requestMatchers(HttpMethod.GET, "/productos")
                        .hasAnyRole("USER", "ADMIN")

                        .requestMatchers(HttpMethod.POST, "/productos")
                        .hasRole("ADMIN")

                        .requestMatchers(HttpMethod.DELETE, "/productos/**")
                        .hasRole("ADMIN")

                        .requestMatchers(HttpMethod.GET, "/libros")
                        .hasAnyRole("USER", "ADMIN")

                        .requestMatchers(HttpMethod.POST, "/libros")
                        .hasRole("ADMIN")

                        .requestMatchers(HttpMethod.PUT, "/libros/**")
                        .hasRole("ADMIN")

                        .requestMatchers(HttpMethod.DELETE, "/libros/**")
                        .hasRole("ADMIN")

                        .anyRequest()
                        .authenticated()
                )

                .httpBasic(Customizer.withDefaults());

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
