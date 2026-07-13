package models.registration.model_examples.lombok;

import io.restassured.http.ContentType;
import net.datafaker.Faker;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.CoreMatchers.notNullValue;

public class RegistrationTestLombokModel {
  @Disabled("temporarily disabled")
  @Test
  void successfulRegistrationTest_with_lombok() {
    Faker faker = new Faker();
    RegistrationBodyLombokModel data = new RegistrationBodyLombokModel();

    String username = faker.name().name();
    String password = faker.name().firstName();

    data.setUsername(username);
    data.setPassword(password);

//    String data = "{\"username\": \"" + userName + "\"," + "\"password\": \""+ password +"\"}";

//    RegistrationBodyPojoModel data = new RegistrationBodyPojoModel();
//    data.setUserName(userName);
//    data.setPassword(password);

    given()
      .body(data)
      .log().all()
      .header("Content-Type", "application/json")
      .contentType(ContentType.JSON)
      .accept(ContentType.JSON)
      .when()
      .post("http://bookclub.qa.guru:8000/api/v1/users/register/")
      .then()
      .log().all()
      .statusCode(201)
      .body("username", is(username))
      .body("id", notNullValue());
  }

}
