
package com.example.FoodService.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class SecurityConfig {

    private final JwtAuthFilter jwtAuthFilter;

    public SecurityConfig(JwtAuthFilter jwtAuthFilter) {
        this.jwtAuthFilter = jwtAuthFilter;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http) throws Exception {

        http
                .csrf(csrf -> csrf.disable())

                .sessionManagement(session ->
                        session.sessionCreationPolicy(
                                SessionCreationPolicy.STATELESS
                        )
                )

                .authorizeHttpRequests(auth -> auth

                        // Allow browser preflight requests
                        .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()

                        // Anyone can view food and uploaded images
                        .requestMatchers(HttpMethod.GET, "/api/foods/**").permitAll()

                        // Only ADMIN can upload images
                        .requestMatchers(HttpMethod.POST, "/api/foods/upload").hasRole("ADMIN")

                        // Only ADMIN can add food
                        .requestMatchers(HttpMethod.POST, "/api/foods/**").hasRole("ADMIN")

                        // Only ADMIN can update food
                        .requestMatchers(HttpMethod.PUT, "/api/foods/**").hasRole("ADMIN")

                        // Only ADMIN can delete food
                        .requestMatchers(HttpMethod.DELETE, "/api/foods/**").hasRole("ADMIN")

                        // Other endpoints require authentication
                        .anyRequest().authenticated()
                )

                .addFilterBefore(
                        jwtAuthFilter,
                        UsernamePasswordAuthenticationFilter.class
                );

        return http.build();
    }
}
