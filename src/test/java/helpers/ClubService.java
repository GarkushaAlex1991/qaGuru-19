package helpers;

import data.ClubsData;
import models.club.ClubBodyModel;
import models.club.ClubResponseModel;
import models.login.LoginBodyModel;
import models.login.LoginResponseModel;
import models.registration.create.SuccessfulRegistrationResponseModel;
import tests.TestBase;

public class ClubService extends TestBase {

  ClubsData data = new ClubsData();
  private final String newUsername = data.username + GenerateRandomSeries.generateRandomSeries();

  ClubBodyModel clubBodyModel = new ClubBodyModel(
    data.bookTitle,
    data.bookAuthors,
    data.publicationYear,
    data.description,
    data.telegramChatLink);

  LoginBodyModel registrationData = new LoginBodyModel(data.username, data.password);

  public SuccessfulRegistrationResponseModel createNewUser() {

    LoginBodyModel loginData = new LoginBodyModel(
        newUsername,
        data.password);

    return api.createNewUser(loginData);
  }

  public ClubResponseModel clubServiceCreateClub() {

    LoginResponseModel loginResponse = api.login(registrationData);
    String token = loginResponse.access();
    String clubId = loginResponse.id();

    return apiClub.create(clubBodyModel, token, clubId);
  }

}
