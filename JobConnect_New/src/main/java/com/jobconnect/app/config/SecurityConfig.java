package com.jobconnect.app.config;

import com.jobconnect.app.repository.UserRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {
 @Bean UserDetailsService userDetailsService(UserRepository users){return email->users.findByEmailIgnoreCase(email).orElseThrow(()->new org.springframework.security.core.userdetails.UsernameNotFoundException("Account not found"));}
 @Bean PasswordEncoder passwordEncoder(){return new BCryptPasswordEncoder();}
 @Bean AuthenticationManager authenticationManager(AuthenticationConfiguration configuration)throws Exception{return configuration.getAuthenticationManager();}
 @Bean SecurityFilterChain securityFilterChain(HttpSecurity http)throws Exception{return http
  .authorizeHttpRequests(auth->auth.requestMatchers("/","/jobs/**","/register","/login","/css/**","/js/**","/images/**","/error").permitAll().requestMatchers("/admin/**").hasRole("ADMIN").anyRequest().authenticated())
  .formLogin(form->form.loginPage("/login").defaultSuccessUrl("/",true).failureUrl("/login?error").permitAll())
  .logout(logout->logout.logoutSuccessUrl("/").permitAll())
  .build();}
}
