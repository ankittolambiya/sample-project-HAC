package com.allianz.ta.capella.cases.post;

import com.allianz.ta.capella.data.PostCasesData;
import com.allianz.ta.capella.requests.HomeAssistanceCasesApiProvider;
import com.allianz.ta.capella.requests.PostCasesRequest;
import org.testng.annotations.Test;

public class PostCasesTest {

  private final PostCasesRequest api = new HomeAssistanceCasesApiProvider().getCasesRequest();

  @Test(description = "Call home assistance cases with only required parameters")
  public void casesOnlyWithOnlyRequiredParameters() {
    String requestBody = PostCasesData.getRequestOnlyRequiredFields();

    api.postCases(requestBody).is201WithSuccessScheme().checkAssistanceCaseIsCreatedInABS();
  }

  @Test(description = "Call home assistance cases with all parameters")
  public void casesOnlyWithAllParameters() {
    String requestBody = PostCasesData.getRequestAllFields();

    api.postCases(requestBody).is201WithSuccessScheme().checkAssistanceCaseIsCreatedInABS();
  }
}
