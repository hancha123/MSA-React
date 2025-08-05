package com.moneyverse.gateway;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.reactive.CorsWebFilter;
import org.springframework.web.cors.reactive.UrlBasedCorsConfigurationSource;

@Configuration
public class CorsGlobalConfig {

	@Value("${vue.server.url}")		// application.yml에 정의 됨
    private String vueServerUrl;
	
	@Value("${react.server.url}")		// application.yml에 정의 됨
    private String reactServerUrl;
	
    @Bean
    public CorsWebFilter corsWebFilter() {
        CorsConfiguration config = new CorsConfiguration();
        //config.addAllowedOrigin("http://localhost:5173"); // Vue dev 서버
        //config.addAllowedOrigin(vueServerUrl); // Vue dev 서버
        
        
        // 여러 프론트엔드 개발 서버 허용 (Vue + React)
        List<String> allowedOrigins = Arrays.asList(
            vueServerUrl,
            reactServerUrl  // React dev 서버
        );
        allowedOrigins.forEach(config::addAllowedOrigin);        
        
        config.addAllowedHeader("*");
        config.addAllowedMethod("*");
        config.setAllowCredentials(true); // 필요한 경우

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config);

        return new CorsWebFilter(source);
    }
}
