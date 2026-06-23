package com.allianz.ta.capella.verifications;

import com.allianz.ta.abs.requests.AbsApiProvider;
import com.allianz.ta.capella.models.cases.PostCasesResponseModel;
import com.allianz.utils.JsonUtils;
import com.allianz.verifications.BFIVerification;
import io.restassured.response.Response;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class PostCasesVerification extends BFIVerification<PostCasesVerification> {

  private PostCasesResponseModel responseModel;
  private static final String SCHEME_PATH_201 = "schemes/cases/201_post_cases_response_scheme.json";

  public PostCasesVerification(Response response) {
    super(response, SCHEME_PATH_201);
    responseModel = JsonUtils.deserialize(getResponseBody(), PostCasesResponseModel.class);
    if (responseModel == null || responseModel.azCaseNumber == null) {
      deserializeToErrorResponseModel();
    }
  }

  public PostCasesVerification checkAssistanceCaseIsCreatedInABS() {
    log.info("Checking that assistance cases is created in ABS");
    new AbsApiProvider()
        .getAbsRsaCislRequest()
        .getAssistanceCase(responseModel.caseId)
        .checkAssistanceCaseExists(responseModel.caseId, responseModel.azCaseNumber);

    return this;
  }

  public String getAzCaseNumber() {
    return responseModel.getAzCaseNumber();
  }
}
