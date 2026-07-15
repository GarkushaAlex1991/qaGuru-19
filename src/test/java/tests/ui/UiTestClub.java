package tests.ui;

import data.ClubsData;
import helpers.ClubService;
import helpers.GenerateRandomSeries;
import models.club.ClubResponseModel;
import models.login.LoginBodyModel;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import tests.TestBase;
import tests.ui.pages.ClubPage;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.*;
import static io.qameta.allure.Allure.step;

public class UiTestClub extends TestBase {

  ClubsData data = new ClubsData();
  ClubPage clubTestPage = new ClubPage();
  ClubService clubService = new ClubService();

  private String newUsername = data.username + GenerateRandomSeries.generateRandomSeries();

  LoginBodyModel loginData = new LoginBodyModel(newUsername, data.password);

  String clubTitle;
  Integer clubId;
  String token;

  @Test
  @DisplayName("Покинуть клуб")
  public void leaveClub() {

    api.createNewUser(loginData);

    ClubResponseModel clubResponseModel = clubService.clubServiceCreateClub();

    token = clubResponseModel.access();
    clubId = clubResponseModel.id();
    clubTitle = clubResponseModel.bookTitle();

    step("Проверка - Не член клуба не может покинуть клуб", () -> {
      clubTestPage
        .openClubCard(token, clubId)
        .leaveClubBtnIsNotExist();
    });

    step("Проверка - Член клуба может покинуть клуб", () -> {
      clubTestPage
        .authOnClubs(newUsername, data.password)
        .goToCard(clubTitle)
        .clickLeaveClub()
        .existingErrorMessage(data.errorMessage);
    });
  }

  @Test
  @DisplayName("Редактирование отзыва")
  public void editingReview() throws InterruptedException {
    api.createNewUser(loginData);

    ClubResponseModel clubResponseModel = clubService.clubServiceCreateClub();

    token = clubResponseModel.access();
    clubId = clubResponseModel.id();
    clubTitle = clubResponseModel.bookTitle();

    clubTestPage
      .openMainPage()
      .authOnClubs(newUsername, data.password)
      .goToCard(clubTitle)
      .clickOnBtnWriteReview()
      .typeGradeField(data.grade)
      .typeReadPagesField(data.page)
      .typeReviewField(data.review)
      .clickBtnSave();

    step("Проверка - созданного отзыва", () -> {
      clubTestPage.reviewingTheCreatedReview(Integer.valueOf(data.page), data.review);
    });

    clubTestPage.clickOnEditingReviewBtn()
      .typeGradeField(data.editingGrade)
      .typeReadPagesField(data.editingPage)
      .typeReviewField(data.editingReview)
      .clickBtnSave();

    step("Проверка - редактирования отзыва", () -> {
      $(".read-pages").shouldHave(text(data.editingPage));
      $(".review-content").shouldHave(text(data.editingReview));
    });
  }

  @Test
  @DisplayName("Удаление отзыва")
  public void deleteReview() throws InterruptedException {
    api.createNewUser(loginData);

    ClubResponseModel clubResponseModel = clubService.clubServiceCreateClub();

    token = clubResponseModel.access();
    clubId = clubResponseModel.id();
    clubTitle = clubResponseModel.bookTitle();

    clubTestPage
      .openMainPage()
      .authOnClubs(newUsername, data.password)
      .goToCard(clubTitle)
      .clickOnBtnWriteReview()
      .typeGradeField(data.grade)
      .typeReadPagesField(data.page)
      .typeReviewField(data.review)
      .clickBtnSave()
      .clickBtnDeleteReview();

    step("Проверка - на удалённый отзыв", () -> {
      clubTestPage.reviewingTheDeletedReview(data.getNoReviewsText);
    });
  }
}
