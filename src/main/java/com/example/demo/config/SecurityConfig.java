package com.example.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import com.example.demo.security.JwtFilter;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http, JwtFilter jwtFilter) throws Exception {

        http
            .authorizeHttpRequests(auth -> auth

                .requestMatchers(HttpMethod.POST, "/login").permitAll()

                .requestMatchers("/swagger-ui/**").permitAll()
                .requestMatchers("/v3/api-docs/**").permitAll()
                .requestMatchers("/v3/api-docs").permitAll()
                .requestMatchers("/swagger-ui/**").permitAll()
                .requestMatchers("/swagger-resources/**").permitAll()
                .requestMatchers("/webjars/**").permitAll()
                .requestMatchers("/auth/**").permitAll()
                .requestMatchers("/actuator/**").permitAll()
                .requestMatchers("/websocket-test.html").permitAll()
                .requestMatchers("/ws/**").permitAll()
                .requestMatchers(HttpMethod.GET, "/empleados/**").authenticated()

                .requestMatchers(HttpMethod.GET, "/empleados").permitAll()
                .requestMatchers(HttpMethod.GET, "/empleados/**").permitAll()

                .requestMatchers("/favicon.ico").permitAll()

                .requestMatchers(HttpMethod.POST, "/empleados").hasRole("ADMIN")
                .requestMatchers(HttpMethod.POST, "/empleados/**").hasRole("ADMIN")

                .requestMatchers(HttpMethod.PUT, "/empleados").hasRole("ADMIN")
                .requestMatchers(HttpMethod.PUT, "/empleados/**").hasRole("ADMIN")

                .requestMatchers(HttpMethod.DELETE, "/empleados").hasRole("ADMIN")
                .requestMatchers(HttpMethod.DELETE, "/empleados/**").hasRole("ADMIN")    
                
                .anyRequest().authenticated()
            )
            .csrf(csrf -> csrf.disable());
            //.httpBasic(Customizer.withDefaults());

        http.addFilterBefore(jwtFilter, org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter.class);
        
        return http.build();

    }

    @Bean
    public UserDetailsService userDetailsService() {

        UserDetails admin = User.withUsername("admin")
                .password(passwordEncoder().encode("1234"))
                .roles("ADMIN")
                .build();   

        UserDetails user = User.withUsername("user")
                .password(passwordEncoder().encode("1234"))
                .roles("USER")
                .build();

        return new InMemoryUserDetailsManager(admin, user);

    }

    @Bean
    public PasswordEncoder passwordEncoder() {

        return new BCryptPasswordEncoder();

    }

}