package lv.bootcamp.shelter.configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {
    @Bean
    public OpenAPI config() {
        return new OpenAPI()
                .info(new Info()
                        .title("UI for animal shelter")
                        .version("v1")
                        .description("endpoints for animal shelter"));
    }
}
