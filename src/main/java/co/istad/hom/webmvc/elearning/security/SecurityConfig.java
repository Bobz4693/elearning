package co.istad.hom.webmvc.elearning.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain apiSecurity(HttpSecurity http) {
        http.oauth2ResourceServer(oauth2 -> oauth2.jwt(Customizer.withDefaults()));
        public SecurityFilterChain apiSecurity(HttpSecurity http) throws Exception {

            http.oauth2ResourceServer(oauth2 ->
                    oauth2.jwt(Customizer.withDefaults()));

            http.authorizeHttpRequests(endpoints -> endpoints
                    http.authorizeHttpRequests(auth -> auth
                                    .requestMatchers(
                                            "/swagger-ui/**",
                                            "/swagger-ui.html",
                                            "/v3/api-docs/**"
                                    )
                                    .permitAll()
                                    .requestMatchers("/api/v1/categories/**")
                            ).permitAll()

                            .requestMatchers(HttpMethod.GET, "/api/v1/categories/**")
                            .permitAll()

                            .anyRequest()
                            .authenticated()
            );

            http.sessionManagement(state -> state
                    .sessionCreationPolicy(SessionCreationPolicy.STATELESS));
            http.sessionManagement(session ->
                    session.sessionCreationPolicy(SessionCreationPolicy.STATELESS));

            http.csrf(AbstractHttpConfigurer::disable);
            http.formLogin(AbstractHttpConfigurer::disable);

            return http.build();
        }
    }
}