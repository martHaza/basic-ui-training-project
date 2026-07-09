package lv.bootcamp.shelter.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;

public class OpenApiConfig {

    @Bean
    public OpenAPI shelterOpenApi() {
        return new OpenAPI()
                .info(new Info()
                        .title("Shelter Animal API")
                        .version("1.0")
                        .description("Endpoints for managing animals: browsing, adding, and adopting."));
    }
}
