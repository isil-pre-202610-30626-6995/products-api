package pe.isil.demo.productsapi.docs;

import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;

@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "Products API",
                version = "1.0",
                description = """
                        REST API for managing products. This API allows you to perform CRUD operations on products, including creating, reading, updating, and deleting product records. MongoDB is used as the database for storing product information.
                        """,
                contact = @Contact(
                        name = "Jorge Mayta"
                )
        )
)
public class OpenApiDocs {
}