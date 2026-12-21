package co.novastack.mwalimuwhatsapp.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {
    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        return http
            .csrf(csrf -> csrf.ignoringRequestMatchers("/api/webhooks/whatsapp/meta"))
            .authorizeHttpRequests(auth -> auth
                .requestMatchers(HttpMethod.GET, "/api/webhooks/whatsapp/meta").permitAll()
                .requestMatchers(HttpMethod.POST, "/api/webhooks/whatsapp/meta").permitAll()
                .requestMatchers("/actuator/health").permitAll()
                .anyRequest().denyAll())
            .build();
    }
}
