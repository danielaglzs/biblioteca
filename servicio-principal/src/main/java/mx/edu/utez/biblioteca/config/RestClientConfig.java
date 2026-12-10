package mx.edu.utez.biblioteca.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class RestClientConfig {

    @Value("${aux.api.url}")
    private String auxApiUrl;

    @Bean
    public RestClient auxRestClient() {
        return RestClient.builder()
                .baseUrl(auxApiUrl)
                .build();
    }
}
