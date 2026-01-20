package com.interview.interviewdemo.security;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.provisioning.JdbcUserDetailsManager;
import org.springframework.security.provisioning.UserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

import javax.sql.DataSource;

@Configuration
public class SecurityConfig {

    @Bean
    public UserDetailsManager userDetailsManager(DataSource dataSource) {

        return new JdbcUserDetailsManager(dataSource);
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        http .csrf(csrf -> csrf.disable())   // 🔴 Disable CSRF for REST APIs
                .authorizeHttpRequests(configurer->
                        configurer
                                .requestMatchers(HttpMethod.GET,"/api/v1/tickets").hasRole("USER")
                                .requestMatchers(HttpMethod.POST,"/api/v1/tickets").hasRole("ADMIN")
                                .requestMatchers(HttpMethod.PUT,"/api/v1/tickets").hasRole("ADMIN")
                                .requestMatchers(HttpMethod.PATCH,"/api/v1/tickets/**").hasRole("ADMIN")

                ).httpBasic(Customizer.withDefaults());

        return http.build();
    }





}
