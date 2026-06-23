package com.allianz.ta.capella.requests;

import com.allianz.ta.capella.verifications.PostCasesVerification;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import lombok.EqualsAndHashCode;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@EqualsAndHashCode(callSuper = true)
public class PostCasesRequest extends HomeAssistanceCasesBaseRequest {

  public PostCasesVerification postCases(String jsonBody) {
    return postCases(jsonBody, defaultContentType);
  }

  public PostCasesVerification postCases(String jsonBody, ContentType contentType) {
    log.info("Making POST call to cases endpoint: {}", jsonBody);

    Response response = post(Endpoints.CASES, jsonBody, defaultContentType, contentType);
    return new PostCasesVerification(response);
  }
}
