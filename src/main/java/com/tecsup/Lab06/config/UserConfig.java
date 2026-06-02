package com.tecsup.Lab06.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@Configuration
public class UserConfig {

    BCryptPasswordEncoder encoder =
            new BCryptPasswordEncoder();
    String pswAdmin = encoder.encode("admin123");
    String pswUser = encoder.encode("user123");


    @Bean
    public InMemoryUserDetailsManager users() {

        return new InMemoryUserDetailsManager(
                User.withUsername("admin")
                        .password(pswAdmin)
                        .roles("ADMIN")
                        .build(),

                User.withUsername("user")
                        .password(pswUser)
                        .roles("USER")
                        .build()
        );
    }
}
