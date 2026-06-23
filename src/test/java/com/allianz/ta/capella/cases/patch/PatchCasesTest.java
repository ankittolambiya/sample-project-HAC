package com.allianz.ta.capella.cases.patch;

import com.allianz.model.jsonpatch.JsonPatchRequestModel;
import com.allianz.ta.capella.data.PatchCasesData;
import com.allianz.ta.capella.data.PostCasesData;
import com.allianz.ta.capella.requests.HomeAssistanceCasesApiProvider;
import com.allianz.ta.capella.requests.PatchCasesRequest;
import com.allianz.ta.capella.requests.PostCasesRequest;
import com.allianz.ta.capella.verifications.PostCasesVerification;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class PatchCasesTest {

  private final PatchCasesRequest api =
      new HomeAssistanceCasesApiProvider().getModifyCasesRequest();
  private final PostCasesRequest apiPostCases =
      new HomeAssistanceCasesApiProvider().getCasesRequest();
  private PostCasesVerification casesResponse;

  @BeforeMethod
  public void createCasesInTest() {
    String requestBody = PostCasesData.getRequestOnlyRequiredFields();
    casesResponse =
        apiPostCases
            .postCases(requestBody)
            .is201WithSuccessScheme()
            .checkAssistanceCaseIsCreatedInABS();
  }

  @Test(
      description = "Modify bp case number by azCaseNumber",
      dataProvider = "getBpCaseNumberValidValues",
      dataProviderClass = PatchCasesData.class)
  public void modifyBpCaseNumberWithValidMinMaxLengthTest(JsonPatchRequestModel model) {
    api.builder()
        .azCaseNumber(casesResponse.getAzCaseNumber())
        .addPatchOperation(model)
        .performRequest()
        .is204NoBody()
        .checkBpCaseNumberChangesApplied(casesResponse.getAzCaseNumber(), model);
  }
}
