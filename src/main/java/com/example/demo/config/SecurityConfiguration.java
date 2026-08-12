package com.example.demo.config;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

@Configuration
public class SecurityConfiguration {
	
	@Bean
	JwtAuthenticationFilter jwtAuthenticationFilter() {
		return new JwtAuthenticationFilter();
	}
	
	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder(); 
	}
	
	{/*@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) {
		http
		.csrf(csrf -> csrf.disable())
		.sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
		.authorizeHttpRequests(auth -> {
			auth.requestMatchers("/users/register","/users/login","/users","/guest","/error").permitAll();
			auth.requestMatchers("/users/**").hasRole("admin");
			//auth.requestMatchers("/admin").hasRole("admin");
			auth.anyRequest().authenticated();
		})
		.addFilterBefore(jwtAuthenticationFilter(), UsernamePasswordAuthenticationFilter.class)
		.exceptionHandling(ex -> ex
			    .authenticationEntryPoint((req, res, e) -> {
			        System.out.println("401 triggered");
			        res.sendError(401, "Authentication required");
			    })
			    .accessDeniedHandler((req, res, e) -> {
			        System.out.println("403 triggered");
			        res.sendError(403,"Forbidden error");
			    })
			)
		.httpBasic(Customizer.withDefaults());		
		return http.build();		
	}*/}
	
	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

	    http
	        .csrf(csrf -> csrf.disable())

	        // Enable CORS
	        .cors(Customizer.withDefaults())

	        .sessionManagement(session ->
	            session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
	        )

	        .authorizeHttpRequests(auth -> auth

	            // Public APIs
	            .requestMatchers(
	                    "/users/register",
	                    "/users/login",
	                    "/users",
	                    "/error"
	            ).permitAll()

	            // Allow CORS preflight
	            .requestMatchers(
	                    org.springframework.http.HttpMethod.OPTIONS,
	                    "/**"
	            ).permitAll()


	            // Admin APIs
	            .requestMatchers("/users/**")
	            .hasRole("admin")

	            .requestMatchers("/api/teachers/**")
	            .hasAnyRole("admin","teacher")
	            //.permitAll()
	            
	            .requestMatchers("/api/classes/**")
	            .hasAnyRole("admin","teacher")
	            
	            .anyRequest().authenticated()
	        )


	        .addFilterBefore(
	                jwtAuthenticationFilter(),
	                UsernamePasswordAuthenticationFilter.class
	        )


	        .exceptionHandling(ex -> ex

	            .authenticationEntryPoint((req,res,e)->{
	                System.out.println("401 triggered");
	                res.sendError(401,"Authentication required");
	            })

	            .accessDeniedHandler((req,res,e)->{
	                System.out.println("403 triggered");
	                res.sendError(403,"Forbidden");
	            })
	        );


	    return http.build();

	}
	
	{/*@Bean
    CorsConfigurationSource corsConfigurationSource() {

        CorsConfiguration configuration = new CorsConfiguration();

        configuration.setAllowedOrigins(
        	    List.of(
        	        "http://localhost:5173"
        	    )
        	);
        
        configuration.setExposedHeaders(
        	    List.of("Authorization")
        	);

        configuration.setAllowedMethods(
                List.of("GET","POST","PUT","DELETE","OPTIONS"));

        configuration.setAllowedHeaders(List.of("*"));

        configuration.setAllowCredentials(true);

        UrlBasedCorsConfigurationSource source =
                new UrlBasedCorsConfigurationSource();

        source.registerCorsConfiguration("/**", configuration);

        return source;
    }*/}
	
	@Bean
	CorsConfigurationSource corsConfigurationSource() {

	    CorsConfiguration configuration =
	            new CorsConfiguration();


	    configuration.setAllowedOrigins(
	            List.of("http://localhost:5173")
	    );


	    configuration.setAllowedMethods(
	            List.of(
	                "GET",
	                "POST",
	                "PUT",
	                "DELETE",
	                "OPTIONS"
	            )
	    );


	    configuration.setAllowedHeaders(
	            List.of("*")
	    );


	    configuration.setExposedHeaders(
	            List.of("Authorization")
	    );


	    configuration.setAllowCredentials(true);


	    UrlBasedCorsConfigurationSource source =
	            new UrlBasedCorsConfigurationSource();


	    source.registerCorsConfiguration(
	            "/**",
	            configuration
	    );


	    return source;
	}
	@Bean
	public AuthenticationManager authenticationManager(AuthenticationConfiguration configure) {
		return configure.getAuthenticationManager();
	}
	
	

}
