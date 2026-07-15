package helpers;

import data.ClubsData;
import models.login.LoginBodyModel;
import models.registration.create.SuccessfulRegistrationResponseModel;
import tests.TestBase;

public class UserService extends TestBase {
  ClubsData data = new ClubsData();

  private String newUsername = data.username + GenerateRandomSeries.generateRandomSeries();


  public LoginBodyModel getUserData() {
    return new LoginBodyModel(newUsername, data.password);
  }

  public Integer serviceCreateUser() {

    LoginBodyModel loginData = getUserData();

    SuccessfulRegistrationResponseModel response =
      api.createNewUser(loginData);

    return response.id();
  }

}
