package com.allianz.ta.capella.verifications;

import static org.apache.http.HttpStatus.SC_ACCEPTED;
import static org.assertj.core.api.Assertions.assertThat;

import com.allianz.model.jsonpatch.JsonPatchRequestModel;
import com.allianz.ta.capella.requests.abs.AssistanceCasesAbsApiProvider;
import com.allianz.ta.capella.requests.abs.AssistanceCasesAbsRequest;
import com.allianz.ta.capella.verifications.abs.AssistanceCasesVerification;
import com.allianz.verifications.BFIVerification;
import io.restassured.response.Response;

public class PatchCasesVerification extends BFIVerification<PatchCasesVerification> {

  private final AssistanceCasesAbsRequest apiCases =
      new AssistanceCasesAbsApiProvider().getAssistanceCasesAbsRequest();

  public PatchCasesVerification(Response response) {
    super(response);
    if (response.statusCode() != SC_ACCEPTED) {
      deserializeToErrorResponseModel();
    }
  }

  public PatchCasesVerification checkBpCaseNumberChangesApplied(
      String azCaseNumber, JsonPatchRequestModel model) {

    String actualBpCaseNumber = null;

    AssistanceCasesVerification response = apiCases.getCaseByAzCaseNumber(azCaseNumber);

    actualBpCaseNumber = response.getBpCaseNumber();

    assertThat(actualBpCaseNumber).isEqualTo(model.value.toString());

    return this;
  }
}
