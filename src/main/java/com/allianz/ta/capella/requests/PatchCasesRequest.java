package com.allianz.ta.capella.requests;

import com.allianz.requests.requestbuilders.PatchRequestBuilder;
import com.allianz.ta.capella.verifications.PatchCasesVerification;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import lombok.EqualsAndHashCode;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@EqualsAndHashCode(callSuper = true)
public class PatchCasesRequest extends HomeAssistanceCasesBaseRequest {

  PatchCasesRequest() {
    super();
  }

  public PatchBpCaseNumberRequestBuilder builder() {
    return new PatchBpCaseNumberRequestBuilder();
  }

  private PatchCasesVerification patchCases(String contentType, String azCaseNumber, String body) {
    log.info("Making PATCH call to: {}", String.format(Endpoints.AZ_CASE_NUMBER, azCaseNumber));
    Response response =
        RestAssured.given()
            .spec(requestSpecification)
            .accept(defaultContentType)
            .header("Content-Type", contentType)
            .body(body)
            .patch(String.format(Endpoints.AZ_CASE_NUMBER, azCaseNumber))
            .andReturn();
    return new PatchCasesVerification(response);
  }

  public class PatchBpCaseNumberRequestBuilder
      extends PatchRequestBuilder<PatchBpCaseNumberRequestBuilder> {

    private String contentType = defaultContentType.toString();
    private String azCaseNumber;
    private String body = null;

    public PatchBpCaseNumberRequestBuilder azCaseNumber(String azCaseNumber) {
      this.azCaseNumber = azCaseNumber;
      return this;
    }

    public PatchBpCaseNumberRequestBuilder body(String body) {
      this.body = body;
      return this;
    }

    public PatchBpCaseNumberRequestBuilder contentType(String contentType) {
      this.contentType = contentType;
      return this;
    }

    @Override
    public PatchCasesVerification performRequest() {
      return patchCases(contentType, azCaseNumber, body == null ? prepareBody() : body);
    }
  }
}
