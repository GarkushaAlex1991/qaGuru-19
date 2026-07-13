package tests.api;

import data.ClubsData;
import models.login.LoginBodyModel;
import models.login.LoginResponseModel;
import models.login.WrongCredantionalsLoginResponseModel;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import tests.TestBase;

import static io.qameta.allure.Allure.step;
import static org.assertj.core.api.Assertions.assertThat;

public class LoginTest extends TestBase {
  ClubsData data = new ClubsData();

  @Test
  @DisplayName("Классический авторизационный тест")
  void successfulRegistrationTest() {
    LoginBodyModel registrationData = new LoginBodyModel(data.username, data.password);

    LoginResponseModel loginResponse = api.login(registrationData);

    step("Проверки", () -> {
      String expectedTokenPath = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9";
      String actualAccess = loginResponse.access();
      String actualRefresh = loginResponse.refresh();

      assertThat(actualAccess).startsWith(expectedTokenPath);
      assertThat(actualRefresh).startsWith(expectedTokenPath);
      assertThat(actualRefresh).isNotEqualTo(actualAccess);
    });
  }

  @Test
  @DisplayName("Тест с невалидным логином")
  void wrongRegistrationTest_Password() {
    LoginBodyModel loginData = new LoginBodyModel(data.username, data.wrongPassword);

    WrongCredantionalsLoginResponseModel loginResponse = api.loginWithWrongCredentials(loginData);

    step("Проверки", () -> {
      String expectedDetailError = "Invalid username or password.";
      String actualActualDetailError = loginResponse.detail();
      assertThat(actualActualDetailError).isEqualTo(expectedDetailError);
    });
  }
}
