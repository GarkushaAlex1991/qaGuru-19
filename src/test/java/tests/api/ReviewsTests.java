package tests.api;

import data.ClubsData;
import helpers.ClubService;
import models.club.ClubResponseModel;
import models.login.LoginBodyModel;
import models.login.LoginResponseModel;

import models.registration.create.SuccessfulRegistrationResponseModel;
import models.reviews.ReviewRequestBodyModel;

import models.reviews.ReviewsResponseModel;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import tests.TestBase;

import static data.ClubsData.*;
import static io.qameta.allure.Allure.step;
import static io.restassured.RestAssured.given;
import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static spec.LoginSpec.loginRequestSpec;

public class ReviewsTests extends TestBase {
  ClubsData data = new ClubsData();
  LoginBodyModel userData = new LoginBodyModel(data.username, data.password);

  @Test
  @DisplayName("Получение списка отзывов")
  public void getReviews() {
    LoginResponseModel loginResponse = api.login(userData);
    String token = loginResponse.access();

    ReviewsResponseModel responseData =
      given()
        .spec(loginRequestSpec)
        .header("Authorization", "Bearer " + token)
        .when()
        .get("/clubs/reviews/")
        .then()
        .statusCode(200)
        .extract()
        .as(ReviewsResponseModel.class);

    System.out.println(responseData);
  }

    @Test
    @DisplayName("Создание отзыва")
    public void createReview() {

        ClubService clubService = new ClubService();

        SuccessfulRegistrationResponseModel user =
          clubService.createNewUser();

        LoginResponseModel loginResponse = api.login(new LoginBodyModel(
              user.username(),
              data.password
          ));

        String token = loginResponse.access();

        ReviewRequestBodyModel requestBody =
          new ReviewRequestBodyModel(
            data.id,
            data.review,
            data.assessment,
            data.readPages
          );

        ReviewsResponseModel responseData =
          apiReviews.createReview(requestBody, token);
    }

  @Test
  @DisplayName("Обновление отзыва - Put")
  public void updateIdReviewPut() {
    Integer id = 1;

    LoginResponseModel loginResponse = api.login(userData);
    String token = loginResponse.access();

    ReviewRequestBodyModel updateBodyModel = new ReviewRequestBodyModel(
      updatePutClub,
      updatePutReview,
      updatePutAssessment,
      updatePutReadPages);

    ReviewsResponseModel responseData = apiReviews.updateReviewPut(updateBodyModel, id, token);

    step("Проверки", () -> {
      assertThat(responseData.club()).isEqualTo(updateBodyModel.club());
      assertThat(responseData.review()).isEqualTo(updateBodyModel.review());
      assertThat(responseData.assessment()).isEqualTo(updateBodyModel.assessment());
      assertThat(responseData.readPages()).isEqualTo(updateBodyModel.readPages());
    });
  }

  @Test
  @DisplayName("Обновление отзыва - Patch")
  public void updateIdReviewPatch() {
    Integer id = 1;

    LoginResponseModel loginResponse = api.login(userData);
    String token = loginResponse.access();

    ReviewRequestBodyModel updateBodyModel = new ReviewRequestBodyModel(
      updatePatchClub,
      updatePatchReview,
      updatePatchAssessment,
      updatePatchReadPages);

    ReviewsResponseModel responseData = apiReviews.updateReviewPatch(updateBodyModel, id, token);

    step("Проверки", () -> {
      assertThat(responseData.club()).isEqualTo(updateBodyModel.club());
      assertThat(responseData.review()).isEqualTo(updateBodyModel.review());
      assertThat(responseData.assessment()).isEqualTo(updateBodyModel.assessment());
      assertThat(responseData.readPages()).isEqualTo(updateBodyModel.readPages());
    });
  }

  @Test
  @DisplayName("Удаление отзыва")
  public void deleteReview() {
    ClubResponseModel clubResponseModel;

    LoginBodyModel registrationData = new LoginBodyModel(data.username, data.password);
    LoginBodyModel userData = new LoginBodyModel(data.username, data.password);
    ReviewRequestBodyModel requestBody = new ReviewRequestBodyModel(club, data.review, assessment, readPages);

    LoginResponseModel loginResponse = api.login(userData);
    String token = loginResponse.access();

    ReviewsResponseModel responseData = apiReviews.createReview(requestBody, token);
    Integer id = responseData.id();

    apiReviews.deleteReview(token, id);

    step("Проверка что id больше не существует", () ->
      apiReviews.getDeletedId(token, id));
  }
}



