package com.allianz.ta.capella.cases.patch;

import static com.allianz.constants.ValidationRule.VALIDATION_RULE_JSON_CONTENT_TYPE;
import static com.allianz.constants.requestenums.ErrorCode.CE002;
import static com.allianz.constants.requestenums.ErrorCode.CE003;
import static com.allianz.constants.requestenums.ErrorCode.CE004;
import static com.allianz.constants.requestenums.ErrorCode.CE014;
import static com.allianz.constants.requestenums.ErrorCode.CE016;
import static com.allianz.constants.requestenums.ErrorCode.CE019;
import static com.allianz.constants.requestenums.ErrorCode.CE031;
import static com.allianz.constants.requestenums.PatchOperation.ADD;
import static com.allianz.constants.requestenums.PatchOperation.REPLACE;
import static com.allianz.ta.capella.data.constants.HomeCaseValidationRules.VR_MIN_ARRAY_ITEMS;
import static com.allianz.ta.capella.data.constants.HomeCaseValidationRules.VR_WRONG_AZ_CASE_NUMBER_FORMAT;
import static com.allianz.ta.capella.data.constants.PatchCasesParameters.AZ_CASE_NUMBER;
import static com.allianz.ta.capella.data.constants.PatchCasesParameters.OP;
import static com.allianz.ta.capella.data.constants.PatchCasesParameters.PATH;
import static com.allianz.ta.capella.data.constants.PatchCasesParameters.VALUE;
import static com.allianz.utils.StringUtils.generateRandomString;
import static com.allianz.utils.builders.ErrorBuilder.error;

import com.allianz.model.jsonpatch.JsonPatchRequestModel;
import com.allianz.ta.capella.data.PatchCasesData;
import com.allianz.ta.capella.data.PostCasesData;
import com.allianz.ta.capella.data.constants.CasesModPatchPath;
import com.allianz.ta.capella.requests.HomeAssistanceCasesApiProvider;
import com.allianz.ta.capella.requests.PatchCasesRequest;
import com.allianz.ta.capella.requests.PostCasesRequest;
import com.allianz.ta.capella.verifications.PostCasesVerification;
import io.restassured.http.ContentType;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class PatchCasesNegativeTest {

  private final PatchCasesRequest api =
      new HomeAssistanceCasesApiProvider().getModifyCasesRequest();
  private final PostCasesRequest apiPostCases =
      new HomeAssistanceCasesApiProvider().getCasesRequest();
  private PostCasesVerification casesResponse;

  @BeforeClass
  public void createPersonInTest() {
    String requestBody = PostCasesData.getRequestOnlyRequiredFields();

    casesResponse =
        apiPostCases
            .postCases(requestBody)
            .is201WithSuccessScheme()
            .checkAssistanceCaseIsCreatedInABS();
  }

  @Test(
      description = "Check error response missing required parameter",
      dataProvider = "getModelsWithMissingRequiredParameter",
      dataProviderClass = PatchCasesData.class)
  public void missingRequiredParameterTest(JsonPatchRequestModel model, String missingParameter) {
    api.builder()
        .azCaseNumber(casesResponse.getAzCaseNumber())
        .addPatchOperation(model)
        .performRequest()
        .is400WithErrorScheme()
        .consistOfError(error(CE003).requiredParameter(missingParameter));
  }

  @Test(description = "Check error response when empty array provided")
  public void emptyResponseArrayTest() {
    api.builder()
        .azCaseNumber(casesResponse.getAzCaseNumber())
        .performRequest()
        .is400WithErrorScheme()
        .consistOfError(
            error(CE004)
                .invalidParameter("[]")
                .validationRule(String.format(VR_MIN_ARRAY_ITEMS, 1)));
  }

  @Test(description = "Check error response when azCaseNumber has invalid length")
  public void invalidAzCaseNumberLengthTest() {
    api.builder()
        .azCaseNumber(PatchCasesData.INVALID_AZ_CASE_NUMBER)
        .addPatchOperation(PatchCasesData.getValidBpCaseNumberPatchRequestModel())
        .performRequest()
        .is400WithErrorScheme()
        .consistOfError(
            error(CE004)
                .invalidParameter(AZ_CASE_NUMBER)
                .validationRule(String.format(VR_WRONG_AZ_CASE_NUMBER_FORMAT)));
  }

  @Test(
      description = "Check error response when bpCaseNumber value has invalid length",
      dataProvider = "getInvalidBpCaseNumberValueLength",
      dataProviderClass = PatchCasesData.class)
  public void invalidBpCaseNumberMinMaxValueLengthTest(JsonPatchRequestModel model, String rule) {
    api.builder()
        .azCaseNumber(casesResponse.getAzCaseNumber())
        .addPatchOperation(model)
        .performRequest()
        .is400WithErrorScheme()
        .consistOfError(
            error(CE004).invalidParameter(String.format(VALUE, 0)).validationRule(rule));
  }

  @Test(description = "Check error response when 'path' has unsupported value ")
  public void unsupportedPathValueTest() {
    JsonPatchRequestModel model =
        new JsonPatchRequestModel("/bpCaseNumber/type", REPLACE, generateRandomString(20));
    api.builder()
        .azCaseNumber(casesResponse.getAzCaseNumber())
        .addPatchOperation(model)
        .performRequest()
        .is400WithErrorScheme()
        .consistOfError(
            error(CE014)
                .invalidParameter(String.format(PATH, 0))
                .supportedValues(CasesModPatchPath.getValues().toArray()));
  }

  @Test(description = "Check error response when 'op' has unsupported value for /bpCaseNumber path")
  public void unsupportedOpValueTest() {
    JsonPatchRequestModel model =
        new JsonPatchRequestModel("/bpCaseNumber", ADD, generateRandomString(20));
    api.builder()
        .azCaseNumber(casesResponse.getAzCaseNumber())
        .addPatchOperation(model)
        .performRequest()
        .is400WithErrorScheme()
        .consistOfError(
            error(CE014).invalidParameter(String.format(OP, 0)).supportedValues("replace"));
  }

  @Test(description = "Check error response when case not found")
  public void azCaseNumberNotFoundTest() {
    api.builder()
        .azCaseNumber(PatchCasesData.AZ_CASE_NUMBER_NOT_FOUND)
        .addPatchOperation(PatchCasesData.getValidBpCaseNumberPatchRequestModel())
        .performRequest()
        .is404WithErrorScheme()
        .consistOfError(error(CE019).invalidParameter(AZ_CASE_NUMBER));
  }

  @Test(description = "Check error response when incorrect ContentType header is submitted")
  public void incorrectContentTypeHeaderIsSubmitted() {
    api.builder()
        .azCaseNumber(casesResponse.getAzCaseNumber())
        .contentType(ContentType.HTML.toString())
        .addPatchOperation(PatchCasesData.getValidBpCaseNumberPatchRequestModel())
        .performRequest()
        .is415WithErrorScheme()
        .containsErrors(error(CE016).validationRule(VALIDATION_RULE_JSON_CONTENT_TYPE));
  }

  @Test(description = "Check error response when general syntax error is in the request")
  public void generalSyntaxErrorIsInTheRequest() {

    api.builder()
        .azCaseNumber(casesResponse.getAzCaseNumber())
        .body("[,]")
        .performRequest()
        .is400WithErrorScheme()
        .containsErrors(error(CE031));
  }

  @Test(description = "Check error response when no body is sent in the request")
  public void noBodyIsSentInTheRequest() {

    api.builder()
        .azCaseNumber(casesResponse.getAzCaseNumber())
        .body("")
        .performRequest()
        .is400WithErrorScheme()
        .containsErrors(error(CE002));
  }
}
