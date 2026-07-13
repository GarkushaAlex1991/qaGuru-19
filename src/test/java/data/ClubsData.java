package data;

import net.datafaker.Faker;
import helpers.GenerateRandomSeries;

public class ClubsData {
  Faker faker = new Faker();

  public String
    username = "qaguru88888",
    newTestUserName = "testUser" + GenerateRandomSeries.generateRandomSeries(),
    password = "qaguru123",
    wrongPassword = "qaguru888";

  public final String
    errorMessage = "Не удалось покинуть клуб",
    getNoReviewsText = "Пока нет отзывов. Будьте первым, кто поделится впечатлениями!",
    grade = "1",
    editingGrade = "2",
    page = "1",
    editingPage = "2",
    review = "someFishTest",
    editingReview = "editingSomeFishTest",
    noReviewsText = "Пока нет отзывов";

  public String
    bookTitle = "NEWbookTitle" + GenerateRandomSeries.generateRandomSeries(),
    bookAuthors = "NEWbookAuthors",
    description = "NEWdescription",
    telegramChatLink = "https://t.me/ams_simferopol/486865";
  public Integer
    publicationYear = 1990,
    id;

  public String
    newBookTitle_PATCH = "updatePatchBookTitle" + GenerateRandomSeries.generateRandomSeries(),
    newBookAuthors_PATCH = "updatePatchBookAuthors",
    newDescription_PATCH = "updatePatchdescription",
    newTelegramChatLink_PATCH = "https://t.me/ams_simferopolupdatePatch/486865";
  public Integer newPublicationYear_PATCH = 2000;

  public String
    newBookTitle_PUT = "updatePutBookTitle" + GenerateRandomSeries.generateRandomSeries(),
    newBookAuthors_PUT = "updatePutBookAuthors",
    newDescription_PUT = "updatePutdescription",
    newTelegramChatLink_PUT = "https://t.me/ams_simferopolupdatePut/486865";
  public Integer newPublicationYear_PUT = 1999;

  public final String
    updateUsername = "updateUsername" + GenerateRandomSeries.generateRandomSeries(),
    updateFirstName = "updateFirstName",
    updateLastName = "updateLastName",
    updateEmail = "userG-12@yandex.ru",
    updateAddr = "testAdrr",
    updateId = "";

  public final static Integer
    club = 6,
    assessment = 2,
    readPages = 5;

  public final static String updatePutReview = "updateTest";
  public final static Integer
    updatePutClub = 1,
    updatePutAssessment = 3,
    updatePutReadPages = 4;

  public final static String updatePatchReview = "updatePatchTest";
  public final static Integer
    updatePatchClub = 1,
    updatePatchAssessment = 2,
    updatePatchReadPages = 2;
}
