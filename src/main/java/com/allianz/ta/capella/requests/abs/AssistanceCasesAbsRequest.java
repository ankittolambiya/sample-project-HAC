package com.allianz.ta.capella.requests.abs;

import static io.restassured.RestAssured.given;

import com.allianz.requests.services.backends.BaseApigeeRequest;
import com.allianz.ta.capella.verifications.abs.AssistanceCasesVerification;
import io.restassured.response.Response;

public class AssistanceCasesAbsRequest extends BaseApigeeRequest {
  private static AssistanceCasesAbsRequest instance;

  public AssistanceCasesAbsRequest(String clientId, String clientSecret) {
    super(clientId, clientSecret);
  }

  static AssistanceCasesAbsRequest getApi(String clientId, String clientSecret) {
    if (instance == null) {
      instance = new AssistanceCasesAbsRequest(clientId, clientSecret);
    }
    return instance;
  }

  public AssistanceCasesVerification getCaseByAzCaseNumber(String azCaseNumber) {
    Response response =
        given()
            .spec(requestSpecification)
            .queryParam("caseNumber", azCaseNumber)
            .get(Endpoints.ASSISTANCE_CASES);
    return new AssistanceCasesVerification(response);
  }

  static class Endpoints {
    private static final String RSA_RESOURCE_PATH = "/RSA/cisl2";
    private static final String ASSISTANCE_CASES = RSA_RESOURCE_PATH + "/assistancecases";
  }
}
