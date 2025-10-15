package ru.netology.hibernate.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

// Объявляем этот класс как конфигурационный файл
@Configuration
@EnableMethodSecurity(securedEnabled = true, jsr250Enabled = true)
public class SecurityConfig {

    @Bean
    public PasswordEncoder encoder() {
        return new BCryptPasswordEncoder();
    }


    // Создание службы пользователей In-Memory
    @Bean
    UserDetailsService userDetailsService() {
        return new InMemoryUserDetailsManager(
                // Создаем два пользователя
                User.withUsername("Andrey")
                        .password(encoder().encode("and"))
                        .roles("WRITE")
                        .build(),
                User.withUsername("Daria")
                        .password(encoder().encode("ddr"))
                        .roles("DELETE")
                        .build(),
                User.withUsername("Olga")
                        .password(encoder().encode("olga"))
                        .roles("READ")
                        .build()
        );
    }

    // Конфигурация HttpSecurity
    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http.formLogin(Customizer.withDefaults())   // Включаем форму входа по умолчанию
                .authorizeHttpRequests((requests) -> requests
//                        .requestMatchers(HttpMethod.GET,"/person/by-city").permitAll() // Разрешаем доступ всем пользователям
                        .anyRequest().authenticated()  // Все остальные запросы требуют аутентификацию
                );

        return http.build();                                       // Возвращаем сконструированную цепочку фильтров
    }
}