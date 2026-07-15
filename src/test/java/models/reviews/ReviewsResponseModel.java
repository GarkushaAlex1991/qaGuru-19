package models.reviews;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public record ReviewsResponseModel(
  Integer id,
  Integer count,
  String next,
  String previous,
  Object[] results,
  Integer club,
  ReviewsUserModel user,
  String review,
  Integer assessment,
  Integer readPages,
  String created,
  String modified,
  String userName) {
}
