package com.allianz.ta.capella.verifications.abs;

import com.allianz.verifications.ApiVerification;
import io.restassured.response.Response;

public class AssistanceCasesVerification extends ApiVerification<AssistanceCasesVerification> {

  public AssistanceCasesVerification(Response response) {
    super(response);
  }

  public String getBpCaseNumber() {
    return getFieldJsonPath("$.[0].externalCaseReference");
  }
}
