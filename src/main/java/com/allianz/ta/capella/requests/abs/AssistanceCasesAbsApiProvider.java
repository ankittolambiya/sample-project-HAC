package com.allianz.ta.capella.requests.abs;

import com.allianz.ta.abs.requests.AbsApiProvider;

public class AssistanceCasesAbsApiProvider extends AbsApiProvider {
  private static final String clientId = "apigee_client_id";
  private static final String clientSecret = "apigee_client_secret";

  public static AssistanceCasesAbsRequest getAssistanceCasesAbsRequest() {
    return AssistanceCasesAbsRequest.getApi(clientId, clientSecret);
  }
}
