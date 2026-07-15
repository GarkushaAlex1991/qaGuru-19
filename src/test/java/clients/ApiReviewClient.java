package clients;

import io.qameta.allure.Step;
import models.login.LoginResponseModel;
import models.reviews.ReviewRequestBodyModel;
import models.reviews.ReviewsResponseModel;

import static io.restassured.RestAssured.given;
import static spec.ClubSpec.successfulClubCreateResponseSpec;
import static spec.LoginSpec.loginRequestSpec;

public class ApiReviewClient {

  @Step("Получение всех отзывов")
  public ReviewsResponseModel getReview(LoginResponseModel body, String token) {
    return given()
      .spec(loginRequestSpec)
      .header("Authorization", "Bearer " + token)
      .body(body)
      .when()
      .get("/clubs/reviews/")
      .then()
       .log().all()
      .spec(successfulClubCreateResponseSpec)
      .extract()
      .as(ReviewsResponseModel.class);
  }

  @Step("Создание отзыва")
  public ReviewsResponseModel createReview(ReviewRequestBodyModel body, String token) {
    return given()
      .spec(loginRequestSpec)
      .body(body)
      .log().all()
      .header("Authorization", "Bearer " + token)
      .when()
      .post("/clubs/reviews/")
      .then()
      .log().all()
      .statusCode(201)
      .extract()
      .as(ReviewsResponseModel.class);
  }

  @Step("Получение отзыва по ID")
  public ReviewsResponseModel getIdReview(Integer id, String token) {
    return given()
      .spec(loginRequestSpec)
      .pathParam("id", id)
      .log().all()
      .header("Authorization", "Bearer " + token)
      .when()
      .get("/clubs/reviews/{id}/")
      .then()
      .statusCode(200)
      .log().all()
      .extract()
      .as(ReviewsResponseModel.class);
  }

  @Step("Обновление отзыва Put")
  public ReviewsResponseModel updateReviewPut(ReviewRequestBodyModel body,Integer id, String token) {
    return given()
      .spec(loginRequestSpec)
      .body(body)
      .pathParam("id", id)
      .header("Authorization", "Bearer " + token)
      .when()
      .put("/clubs/reviews/{id}/")
      .then()
      .statusCode(200)
      .log().all()
      .extract()
      .as(ReviewsResponseModel.class);
  }

  @Step("Обновление отзыва Patch")
  public ReviewsResponseModel updateReviewPatch(ReviewRequestBodyModel body,Integer id, String token) {
    return given()
      .spec(loginRequestSpec)
      .body(body)
      .pathParam("id", id)
      .header("Authorization", "Bearer " + token)
      .when()
      .patch("/clubs/reviews/{id}/")
      .then()
      .statusCode(200)
      .log().all()
      .extract()
      .as(ReviewsResponseModel.class);
  }

  @Step("Удаление отзыва")
  public void deleteReview(String token, Integer id) {
    given()
      .spec(loginRequestSpec)
      .header("Authorization", "Bearer " + token)
      .pathParam("id", id)
      .when()
      .delete("/clubs/reviews/{id}/")
      .then()
      .statusCode(204);
  }

  @Step("Чтение несуществующего id, после удаления")
  public void getDeletedId(String token, Integer id) {
    given()
      .spec(loginRequestSpec)
      .header("Authorization", "Bearer " + token)
      .pathParam("id", id)
      .when()
      .get("/clubs/{id}/")
      .then()
      .statusCode(404);
  }

}
