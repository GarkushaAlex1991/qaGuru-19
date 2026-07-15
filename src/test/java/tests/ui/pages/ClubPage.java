package tests.ui.pages;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Configuration.baseUrl;
import static com.codeborne.selenide.Selenide.*;

public class ClubPage {

  public final SelenideElement
    userName = $("#username"),
    passWord = $("#password"),
    btnSubmit = $(".submit-btn"),
    btnLeave = $(".leave-btn"),
    btnWriteReview = $(".add-review-btn"),
    btnEditing = $(".edit-review-btn"),
    btnSave  = $(".save-btn"),
    btnDeleteReview = $(".delete-review-btn"),
    assessmentField = $("#assessment"),
    readPagesField = $("#readPages"),
    reviewField = $("#review"),
    error = $(".error");

  @Step("Открытие главной страницы")
  public ClubPage openMainPage() {
    open(baseUrl);

    return this;
  }

  @Step("Открытие карточки клуба")
  public ClubPage openClubCard(String token, Integer clubId) {
    open(baseUrl);

    executeJavaScript("localStorage.setItem('access', arguments[0]);", token);

    open("https://book-club.qa.guru/clubs/" + clubId);

    return this;
  }

  @Step("Авторизация")
  public ClubPage authOnClubs(String username, String password) throws InterruptedException {
    $("[data-testid='signin-link']").click();

    userName.setValue(username);
    passWord.setValue(password);

    btnSubmit.click();

    return this;
  }

  @Step("Переход к предпоследней карточке")
  public ClubPage openEditingCard(String clubTitle) {
    $(".pagination-buttons button:nth-last-child(2)").click();

    $$(".club-card")
      .filter(Condition.text(clubTitle))
      .first()
      .$(".open-btn")
      .shouldHave(text("Открыть страницу"))
      .click();

    return this;
  }

  @Step("Переход к предпоследней карточке")
  public ClubPage goToCard(String clubTitle) {
    $(".pagination-buttons button:nth-last-child(2)").click();

    $$(".club-card")
      .filter(Condition.text(clubTitle))
      .first()
      .$(".join-btn")
      .shouldHave(text("Присоединиться"))
      .click();

    return this;
  }

  @Step("Открыть любую карточку")
  public ClubPage openAnyCard() {
    $(".club-card")
      .shouldHave(text("Project Hail Mary"))
      .$(".open-btn")
      .click();

    return this;
  }

  @Step("Клик по кнопке покинуть клуб")
  public ClubPage clickLeaveClub() {
    btnLeave.click();
    confirm();

    return this;
  }

  @Step("Проверка на отсутствие кнопки 'Покинуть клуб'")
  public ClubPage leaveClubBtnIsNotExist() {
    $(btnLeave).shouldNotBe();

    return this;
  }

  @Step("Проверка на отсутствие ошибки")
  public ClubPage existingErrorMessage(String value) {
    $(btnLeave);

    return this;
  }

  @Step("Клик по кнопке создать отзыв")
  public ClubPage clickOnBtnWriteReview() {
    btnWriteReview.click();

    return this;
  }

  @Step("Клик по кнопке редактирования отзыва")
  public ClubPage clickOnEditingReviewBtn() {
    btnEditing.click();

    return this;
  }

  @Step("Редактирование поля оценка")
  public ClubPage typeGradeField(String value) {
    assessmentField.clear();
    assessmentField.setValue(value);

    return this;
  }

  @Step("Редактирование поля прочитанных страниц")
  public ClubPage typeReadPagesField(String value) {
    readPagesField.clear();
    readPagesField.setValue(value);

    return this;
  }

  @Step("Редактирование поля отзыв")
  public ClubPage typeReviewField(String value) {
    reviewField.clear();
    reviewField.setValue(value);

    return this;
  }

  @Step("Клик по кнопке сохранить")
  public ClubPage clickBtnSave() {
    btnSave.click();

    return this;
  }

  @Step("Клик по кнопке удалить отзыв")
  public ClubPage clickBtnDeleteReview() {
    btnDeleteReview.click();

    confirm();
    return this;
  }

  @Step("Проверка - созданного отзыва")
  public ClubPage reviewingTheCreatedReview(Integer page, String review) {
    $(".read-pages").shouldHave(text(String.valueOf(page)));
    $(".review-content").shouldHave(text(review));
    return this;
  }

  @Step("Проверка - удалённого отзыва")
  public ClubPage reviewingTheDeletedReview(String value) {
    $(".no-reviews").shouldHave(text(value));
    return this;
  }


}
