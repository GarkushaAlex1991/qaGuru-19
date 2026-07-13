package models.club;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record ClubResponseModel(
  Integer id,
  String bookTitle,
  String bookAuthors,
  Integer publicationYear,
  String description,
  String telegramChatLink,
  String owner,
  List<Integer> members,
  List<Object> reviews,
  String created,
  String access,
  String refresh,
  String modified) {}
