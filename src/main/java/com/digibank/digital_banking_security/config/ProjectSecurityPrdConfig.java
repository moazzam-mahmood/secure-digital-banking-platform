package com.digibank.digital_banking_security.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.security.authentication.password.CompromisedPasswordChecker;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.password.HaveIBeenPwnedRestApiPasswordChecker;

import static org.springframework.security.config.Customizer.withDefaults;

@Configuration
@Profile("prod")
public class ProjectSecurityPrdConfig {

    @Bean
    SecurityFilterChain defaultSecurityFilterChain(HttpSecurity http) {
        /*http.authorizeHttpRequests((requests) -> requests.anyRequest().denyAll());*/
        http.csrf(httpSecurityCsrfConfigurer -> httpSecurityCsrfConfigurer.disable())
                .authorizeHttpRequests((requests) -> requests
                    .requestMatchers("/myAccount", "/myLoans", "/myCards", "/myBalance").authenticated()
                    .requestMatchers("/notices","/contact", "/welcome", "/error", "/register").permitAll());
//        http.formLogin(httpSecurityFormLoginConfigurer -> httpSecurityFormLoginConfigurer.disable());
        http.formLogin(withDefaults());
        http.httpBasic(withDefaults());
        return http.build();
    }

   /*     ************ When using default jpbc/in-memory user detail manager **********
   @Bean
    public UserDetailsService userDetailsService(DataSource dataSource) {
        return new JdbcUserDetailsManager(dataSource);


       *//*  ***********  Use Incase of In-memory saving of user details  *************
       UserDetails user = User.withUsername("user").password("{noop}DigiBank@12345").authorities("read").build();
        UserDetails admin = User.withUsername("admin")
                                .password("{bcrypt}$2a$12$AziKZ/NaxMc7Xnx254wOG.yfL8hWmonFpdk.HX1VEmQxM/EtyGGsG")
                                .authorities("admin").build();*//*

        *//*return new InMemoryUserDetailsManager(user, admin);*//*

    }*/

    @Bean
    public PasswordEncoder passwordEncoder() {
        return PasswordEncoderFactories.createDelegatingPasswordEncoder();
    }

    @Bean
    public CompromisedPasswordChecker compromisedPasswordChecker() {
        return new HaveIBeenPwnedRestApiPasswordChecker();
    }

}
