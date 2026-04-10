package org.acme.resource;

import io.quarkus.test.junit.QuarkusTest;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.CoreMatchers.notNullValue;

@QuarkusTest
public class SpesaResourceTest {

    @Test
    public void testPingEndpoint() {
        given()
          .when().get("/ping")
          .then()
             .statusCode(200)
             .body(is("pong"));
    }

    @Test
    public void testCreateExpenseValid() {
        String validJson = "{\"descrizione\":\"Acquisto libro\", \"importo\":19.99, \"categoria\":\"Educazione\"}";

        given()
          .contentType(ContentType.JSON)
          .body(validJson)
        .when().post("/expenses")
        .then()
           .statusCode(201)
           .body("id", notNullValue())
           .body("descrizione", is("Acquisto libro"));
    }

    @Test
    public void testCreateExpenseInvalidAmount() {
        // Importo negativo non valido
        String invalidJson = "{\"descrizione\":\"Acquisto libro\", \"importo\":-5.00, \"categoria\":\"Educazione\"}";

        given()
          .contentType(ContentType.JSON)
          .body(invalidJson)
        .when().post("/expenses")
        .then()
           .statusCode(400);
    }
    
    @Test
    public void testCreateExpenseEmptyDescription() {
        // Descrizione vuota non valida
        String invalidJson = "{\"descrizione\":\"\", \"importo\":10.00, \"categoria\":\"Educazione\"}";

        given()
          .contentType(ContentType.JSON)
          .body(invalidJson)
        .when().post("/expenses")
        .then()
           .statusCode(400);
    }
}
