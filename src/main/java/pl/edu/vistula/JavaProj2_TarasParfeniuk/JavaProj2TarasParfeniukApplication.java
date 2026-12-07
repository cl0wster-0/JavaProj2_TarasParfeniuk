package pl.edu.vistula.JavaProj2_TarasParfeniuk;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@OpenAPIDefinition(info = @Info(title = "Products API for Vistula", version = "1.0", description = "Products Information"))
public class JavaProj2TarasParfeniukApplication {

	public static void main(String[] args) {
		SpringApplication.run(JavaProj2TarasParfeniukApplication.class, args);
	}

}
