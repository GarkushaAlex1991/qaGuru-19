package tests;

import allure.CustomAllureListener;
import clients.ApiReviewClient;
import clients.AuthClient;
import clients.ApiClubClient;
import io.restassured.RestAssured;
import org.junit.jupiter.api.BeforeEach;
import com.codeborne.selenide.Configuration;

public class TestBase {

  protected AuthClient api = new AuthClient();
  protected ApiClubClient apiClub = new ApiClubClient();
  protected ApiReviewClient apiReviews = new ApiReviewClient();

  @BeforeEach
  public void setUp() {
    RestAssured.baseURI = "https://book-club.qa.guru";
    RestAssured.basePath = "/api/v1";

    Configuration.baseUrl = "https://book-club.qa.guru";
    Configuration.browserSize = "1920x1080";
    System.setProperty("https.protocols", "TLSv1.2");
    RestAssured.filters(CustomAllureListener.withCustomTemplate());
  }

}
