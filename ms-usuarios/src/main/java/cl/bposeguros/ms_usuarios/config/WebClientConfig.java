package cl.bposeguros.ms_usuarios.config;

import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

// @LoadBalanced le ensena al WebClient a entender direcciones como "http://ms-notificaciones":
// antes de llamar, le pregunta a Eureka en que IP y puerto esta ese microservicio.
@Configuration
public class WebClientConfig {

    @Bean
    @LoadBalanced
    public WebClient.Builder webClientBuilder() {
        return WebClient.builder();
    }
}
