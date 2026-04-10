package app.infrastructure.config; // <--- Asegúrate de que el package coincida

import app.domain.service.TransferenciaService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfig {

    @Bean
    public TransferenciaService transferenciaService() {
        return new TransferenciaService();
    }
}