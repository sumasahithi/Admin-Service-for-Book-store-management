package Admin.Service.Application.Admin_Service.configuration;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import static java.awt.SystemColor.info;

@OpenAPIDefinition
@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI basicOpenAPI() {
        return new OpenAPI().info(new Info()
                .title("Admin Service Application of Book Store Management")
                        .version("2.8.9")
        .description("It is a Admin service application of Store Management where Admin can add the books to the book store"));
    }
}
