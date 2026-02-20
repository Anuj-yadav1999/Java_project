package com.learn.bookstore.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;

// ============================================================================
// LESSON: @Configuration & @Bean — Spring's Configuration System
// ============================================================================
// @Configuration marks this class as a source of Bean definitions.
//
// WHAT IS A BEAN?
// A Bean is simply an object that Spring creates, manages, and provides
// wherever needed (via dependency injection). Examples:
//   - Your services (@Service) → automatically a bean
//   - Your controllers (@RestController) → automatically a bean
//   - Custom objects defined with @Bean → manually registered beans
//
// BEAN LIFECYCLE:
//   1. Spring starts → scans for @Component, @Service, @Repository, etc.
//   2. Creates instances (beans) and stores them in the "Application Context"
//   3. Injects beans wherever @Autowired or constructor injection is used
//   4. Application runs...
//   5. Spring shuts down → destroys beans
//
// By default, beans are SINGLETONS — one instance shared across the app.
// ============================================================================

@Configuration
public class AppConfig {

    // @Bean registers the return value as a Spring-managed bean.
    // Any component can then have CorsFilter injected automatically.
    @Bean
    public CorsFilter corsFilter() {
        CorsConfiguration config = new CorsConfiguration();
        config.setAllowCredentials(true);
        config.addAllowedOriginPattern("*");
        config.addAllowedHeader("*");
        config.addAllowedMethod("*");

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/api/**", config);

        return new CorsFilter(source);
    }
}
