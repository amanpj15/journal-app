package com.edigest.journalApp.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfiguration;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.edigest.journalApp.filter.JwtFilter;
import com.edigest.journalApp.service.UserDetailsServiceImpl;

@Configuration
@EnableWebSecurity
@Profile("dev")
public class SecurityConfig {

	@Autowired
    private UserDetailsServiceImpl userDetailsService;

    @Autowired
    private JwtFilter jwtFilter;

	  @Bean
	    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
	        return http.authorizeHttpRequests(request -> request
	                        .requestMatchers("/public/**").permitAll()
	                        .requestMatchers("/journal/**", "/user/**").authenticated()
	                        .requestMatchers("/admin/**").hasRole("ADMIN")
	                        .anyRequest().permitAll()
//	                        .requestMatchers("/user/**").authenticated()
//	                        .requestMatchers("/admin/**").hasRole("ADMIN")
//	                        .anyRequest().authenticated()
	                        )
	        		.csrf(AbstractHttpConfigurer::disable)
//Enables HTTP Basic authentication, where the client sends username and password in the HTTP Authorization header.
//	                .httpBasic(Customizer.withDefaults()) 
	        		.addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class)
//	  phele JwtFilter chl jayega, uske baad baaki ke filters then controller      		
	                .build();
	    }
	  
	  @Bean
	    public AuthenticationManager authenticationManager(AuthenticationConfiguration authConfig) throws Exception {
	        return authConfig.getAuthenticationManager();
	    }
	  
	  @Autowired
	    public void configureGlobal(AuthenticationManagerBuilder auth) throws Exception {
	        auth.userDetailsService(userDetailsService).passwordEncoder(passwordEncoder());
	    }

	  @Bean
	    public PasswordEncoder passwordEncoder() {
	        return new BCryptPasswordEncoder();
	    }
	  
	
}