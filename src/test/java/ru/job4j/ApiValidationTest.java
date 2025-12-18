package ru.job4j;

import com.atlassian.oai.validator.restassured.OpenApiValidationFilter;
import io.restassured.RestAssured;
import org.junit.Test;

public class ApiValidationTest {
    // Указываем путь к файлу спецификации swagger.yaml
    private static final OpenApiValidationFilter validationFilter =
            new OpenApiValidationFilter("swagger.yaml");

    @Test
    public void testSomeEndpoint() {
        RestAssured.given()
                .filter(validationFilter) // Применяем фильтр для проверки соответствия спецификации
                .when()
                .get("http://localhost:8080/calc/")
                .then()
                .assertThat()
                .statusCode(200);
    }
}
