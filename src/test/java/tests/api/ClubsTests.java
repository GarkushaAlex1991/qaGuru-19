package tests.api;

import data.ClubsData;
import helpers.ClubService;
import helpers.UserService;
import models.club.ClubBodyModel;
import models.club.ClubResponseModel;
import models.login.LoginBodyModel;
import models.login.LoginResponseModel;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import tests.TestBase;

import static io.qameta.allure.Allure.step;
import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

public class ClubsTests extends TestBase {
  ClubsData data = new ClubsData();
  String clubId = "66";
  LoginBodyModel registrationData = new LoginBodyModel(data.username, data.password);

  ClubBodyModel clubBodyModel = new ClubBodyModel(
    data.bookTitle,
    data.bookAuthors,
    data.publicationYear,
    data.description,
    data.telegramChatLink);

  @Test
  @DisplayName("Cоздание клуба")
  public void createClub() {
    ClubService clubService = new ClubService();

    ClubResponseModel clubResponseModel = clubService.clubServiceCreateClub();

    step("Проверки", () -> {
      assertThat(clubResponseModel.bookTitle()).isEqualTo(clubBodyModel.bookTitle());
      assertThat(clubResponseModel.bookAuthors()).isEqualTo(clubBodyModel.bookAuthors());
      assertThat(clubResponseModel.publicationYear()).isEqualTo(clubBodyModel.publicationYear());
      assertThat(clubResponseModel.description()).isEqualTo(clubBodyModel.description());
      assertThat(clubResponseModel.telegramChatLink()).isEqualTo(clubBodyModel.telegramChatLink());
    });

    System.out.println(clubResponseModel);
  }

  @Test
  @DisplayName("Получение клуба по id")
  public void readClub() {
    String id = clubId;

    LoginResponseModel loginResponse = api.login(registrationData);
    String token = loginResponse.access();

    ClubResponseModel clubResponseModel = apiClub.read(clubBodyModel, token, id);

    step("Проверки", () -> {
      assertThat(clubResponseModel.id()).isEqualTo(clubId);
      assertThat(clubResponseModel.bookAuthors()).isNotEmpty();
      assertThat(clubResponseModel.publicationYear()).isNotNull();
      assertThat(clubResponseModel.description()).isNotEmpty();
      assertThat(clubResponseModel.telegramChatLink()).isNotEmpty();
    });
  }

  @Test
  @DisplayName("Обновление клуба - Patch")
  public void updateClub_Patch() {
    ClubBodyModel updateBodyModel = new ClubBodyModel(
      data.newBookTitle_PATCH,
      data.newBookAuthors_PATCH,
      data.newPublicationYear_PATCH,
      data.newDescription_PATCH,
      data.newTelegramChatLink_PATCH
    );

    LoginResponseModel loginResponse = api.login(registrationData);
    String token = loginResponse.access();

    ClubResponseModel createClub = apiClub.create(clubBodyModel, token, clubId);
    Integer id = createClub.id();

    ClubResponseModel clubResponseModel = apiClub.update_Patch(updateBodyModel, token, id);

    step("Проверки", () -> {
      assertThat(clubResponseModel.bookTitle()).isEqualTo(updateBodyModel.bookTitle());
      assertThat(clubResponseModel.bookAuthors()).isEqualTo(updateBodyModel.bookAuthors());
      assertThat(clubResponseModel.publicationYear()).isEqualTo(updateBodyModel.publicationYear());
      assertThat(clubResponseModel.description()).isEqualTo(updateBodyModel.description());
      assertThat(clubResponseModel.telegramChatLink()).isEqualTo(updateBodyModel.telegramChatLink());
    });
  }

  @Test
  @DisplayName("Обновление клуба - Put")
  public void updateClub_Put() {
    ClubBodyModel updateBodyModel = new ClubBodyModel(
      data.newBookTitle_PUT,
      data.newBookAuthors_PUT,
      data.newPublicationYear_PUT,
      data.newDescription_PUT,
      data.newTelegramChatLink_PUT
    );

    LoginResponseModel loginResponse = api.login(registrationData);
    String token = loginResponse.access();

    ClubResponseModel createClub = apiClub.create(clubBodyModel, token, clubId);
    Integer id = createClub.id();

    ClubResponseModel clubResponseModel = apiClub.update_Put(updateBodyModel, token, String.valueOf(id));

    step("Проверки", () -> {
      assertThat(clubResponseModel.bookTitle()).isEqualTo(updateBodyModel.bookTitle());
      assertThat(clubResponseModel.bookAuthors()).isEqualTo(updateBodyModel.bookAuthors());
      assertThat(clubResponseModel.publicationYear()).isEqualTo(updateBodyModel.publicationYear());
      assertThat(clubResponseModel.description()).isEqualTo(updateBodyModel.description());
      assertThat(clubResponseModel.telegramChatLink()).isEqualTo(updateBodyModel.telegramChatLink());
    });
  }

  @Test
  @DisplayName("Удаление клуба")
  public void deleteClub() {
    ClubResponseModel clubResponseModel;

    LoginResponseModel loginResponse = api.login(registrationData);
    String token = loginResponse.access();

    clubResponseModel = apiClub.create(clubBodyModel, token, clubId);
    Integer id = clubResponseModel.id();

    apiClub.deleteClub(token, id);

    step("Проверка что id больше не существует", () ->
      apiClub.getDeletedIdClub(token, String.valueOf(id)));
  }
}
