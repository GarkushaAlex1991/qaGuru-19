package tests.api;

import data.ClubsData;
import helpers.GenerateRandomSeries;

import models.login.*;
import models.registration.create.SuccessfulRegistrationResponseModel;
import models.user.UpdateUserBodyModelPatch;
import models.user.UpdateUserBodyModelPut;
import models.user.UpdateUserResponseModelPatch;
import models.user.UpdateUserResponseModelPut;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import tests.TestBase;

import static io.qameta.allure.Allure.step;
import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

public class UpdateUserTest extends TestBase {
  ClubsData data = new ClubsData();

  @Test
  @DisplayName("Тест - обновление данных пользователя - PATCH")
  void updateUser_PATCH() {
    LoginBodyModel userData = new LoginBodyModel(data.newTestUserName, data.password);

    UpdateUserBodyModelPatch requestBody = new UpdateUserBodyModelPatch(
      data.updateUsername,
      data.updateFirstName,
      data.updateLastName,
      data.updateEmail);

    SuccessfulRegistrationResponseModel registrationResponse = api.createNewUser(userData);

    LoginResponseModel loginResponse = api.login(userData);

    String token = loginResponse.access();

    UpdateUserResponseModelPatch updateResponseModel = api.updateUser_PATCH(requestBody, token);

    System.out.println(data.updateEmail);

    step("Проверка данКороных", () -> {
      assertThat(updateResponseModel.username()).isEqualTo(data.updateUsername);
      assertThat(updateResponseModel.firstName()).isEqualTo(data.updateFirstName);
      assertThat(updateResponseModel.lastName()).isEqualTo(data.updateLastName);
      assertThat(updateResponseModel.email()).isEqualTo(data.updateEmail);
    });
  }

  /// PUT
  @Test
  @DisplayName("Тест - обновление данных пользователя PUT")
  void updateUser_PUT() {
    LoginBodyModel userData = new LoginBodyModel(data.newTestUserName, data.password);
    UpdateResponseModel_Put updateUserDataPut = new UpdateResponseModel_Put(
      data.updateUsername, data.updateFirstName,
      data.updateLastName, data.updateEmail);


    api.createNewUser(userData);


    LoginResponseModel loginResponse = api.login(userData);
    String token = loginResponse.access();

    UpdateUserBodyModelPut requestBody = new UpdateUserBodyModelPut(
      data.updateUsername,
      data.updateFirstName,
      data.updateLastName,
      data.updateEmail
    );

    UpdateUserResponseModelPut updateResponse = api.updateUser_PUT(requestBody, token);

    step("Проверка данных", () -> {
      assertThat(updateResponse.username()).isEqualTo(data.updateUsername);
      assertThat(updateResponse.firstName()).isEqualTo(data.updateFirstName);
      assertThat(updateResponse.lastName()).isEqualTo(data.updateLastName);
      assertThat(updateResponse.email()).isEqualTo(data.updateEmail);
    });
  }
}
