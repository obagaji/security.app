package com.seurity.app.controllerSecurity;


import com.seurity.app.entity.UserClass;
import com.seurity.app.entity.UserService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authorization.AuthorityAuthorizationDecision;
import org.springframework.security.authorization.AuthorizationDecision;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.JdbcUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityClass {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity httpSecurity)
    {
        return httpSecurity
                .csrf(AbstractHttpConfigurer::disable)
                .cors(AbstractHttpConfigurer::disable)
                .authorizeHttpRequests(authorize -> authorize
                        .requestMatchers("/sale").authenticated()
                        .requestMatchers("/customer").permitAll()
                                .requestMatchers("/all").permitAll()
                                .requestMatchers("/add").permitAll()
                        .anyRequest().authenticated()
                      /*  .requestMatchers("/company").access((auth,
                                                             request) ->{
                           var authenticate = auth.get();
                           if (authenticate.getPrincipal() instanceof )
                               new AuthorizationDecision(true);
                        }*///)
                )
                .userDetailsService(userDetailsService())
                .formLogin(Customizer.withDefaults())

                .build();
    }
    @Bean
    public UserDetailsService userDetailsService()
    {
        return new UserService();
    }
    @Bean
    public PasswordEncoder passwordEncoder()
    {
        return NoOpPasswordEncoder.getInstance();
    }



}
