package com.allianz.ta.capella.cases.post;

import static com.allianz.constants.ValidationRule.CORPORATE_CONTRACT_NUMBER_NOT_EXIST;
import static com.allianz.constants.ValidationRule.VALIDATION_RULE_EMAIL;
import static com.allianz.constants.requestenums.ErrorCode.CE003;
import static com.allianz.constants.requestenums.ErrorCode.CE004;
import static com.allianz.constants.requestenums.ErrorCode.CE005;
import static com.allianz.constants.requestenums.ErrorCode.CE014;
import static com.allianz.constants.requestenums.ErrorCode.CE029;
import static com.allianz.ta.capella.data.PostCasesData.INVALID_AZ_CORPORATE_CONTRACT_NUMBER;
import static com.allianz.ta.capella.data.constants.CasesFields.BP_CASE_NUMBER;
import static com.allianz.ta.capella.data.constants.CasesFields.EMAIL;
import static com.allianz.ta.capella.data.constants.CasesFields.INCIDENT_COUNTRY_CODE;
import static com.allianz.ta.capella.data.constants.HomeCaseValidationRules.VR_MAX_CHARS;
import static com.allianz.ta.capella.data.constants.HomeCaseValidationRules.VR_MIN_ARRAY_ITEMS;
import static com.allianz.ta.capella.data.constants.HomeCaseValidationRules.VR_MIN_CHARS;
import static com.allianz.ta.capella.data.constants.HomeCaseValidationRules.VR_NO_MATCH_IN_DATA_LIST;
import static com.allianz.utils.StringUtils.generateRandomString;
import static com.allianz.utils.builders.ErrorBuilder.error;

import com.allianz.ta.abs.requests.AbsApiProvider;
import com.allianz.ta.abs.requests.AbsSharedRequest;
import com.allianz.ta.capella.data.PostCasesData;
import com.allianz.ta.capella.data.constants.CasesFields;
import com.allianz.ta.capella.requests.HomeAssistanceCasesApiProvider;
import com.allianz.ta.capella.requests.PostCasesRequest;
import com.allianz.utils.JsonUtils;
import com.allianz.utils.StringUtils;
import org.testng.annotations.Test;

public class PostCasesNegativeTest {

  private final PostCasesRequest api = new HomeAssistanceCasesApiProvider().getCasesRequest();

  private final AbsSharedRequest absApi = new AbsApiProvider().getAbsSharedRequest();

  @Test(
      description = "Cases response when required parameter is missing",
      dataProvider = "getRequiredFields",
      dataProviderClass = PostCasesData.class)
  public void casesWhenRequiredParameterIsMissing(String field) {
    String requestAllFields = PostCasesData.getRequestMultipleObjects();
    String requestJson = JsonUtils.removeFieldByJsonPath(requestAllFields, field);

    api.postCases(requestJson)
        .is400WithErrorScheme()
        .containsError(error(CE003).requiredParameter(field));
  }

  @Test(
      description = "Cases response when parameter has exceeded value",
      dataProvider = "geFieldsWithMaxLength",
      dataProviderClass = PostCasesData.class)
  public void casesWhenParameterHasExceededValue(String field, int maxLength) {
    String requestAllFields = PostCasesData.getRequestMultipleObjects();
    String exceededValue = StringUtils.generateRandomString(maxLength + 1);
    String requestJson = JsonUtils.changeFieldValueJsonPath(requestAllFields, field, exceededValue);
    String validationRule = String.format(VR_MAX_CHARS, maxLength);

    api.postCases(requestJson)
        .is400WithErrorScheme()
        .containsError(error(CE004).validationRule(field, validationRule));
  }

  @Test(
      description = "Cases response when required string parameter has empty value",
      dataProvider = "getRequiredStringFieldsWithEmptyValue",
      dataProviderClass = PostCasesData.class)
  public void casesWhenRequiredStringParameterHasEmptyValue(String field, String value) {
    String requestAllFields = PostCasesData.getRequestMultipleObjects();
    String requestJson = JsonUtils.changeFieldValueJsonPath(requestAllFields, field, value);
    api.postCases(requestJson)
        .is400WithErrorScheme()
        .containsError(error(CE003).requiredParameter(field));
  }

  @Test(
      description = "Cases response when required array parameter is empty",
      dataProvider = "getRequiredArrayFieldsWithEmptyValue",
      dataProviderClass = PostCasesData.class)
  public void casesWhenRequiredArrayParameterIsEmpty(String field, String value) {
    String requestAllFields = PostCasesData.getRequestMultipleObjects();
    String requestJson = JsonUtils.changeFieldValueJsonPath(requestAllFields, field, value);
    api.postCases(requestJson)
        .is400WithErrorScheme()
        .containsError(
            error(CE004)
                .invalidParameter(field)
                .validationRule(String.format(VR_MIN_ARRAY_ITEMS, 1)));
  }

  @Test(
      description = "Cases response when parameter has unsupported value",
      dataProvider = "getFieldsWithUnsupportedValue",
      dataProviderClass = PostCasesData.class)
  public void casesWhenParameterHasUnsupportedValue(
      String field, String value, Object[] expectedValues) {

    String requestAllFields = PostCasesData.getRequestMultipleObjects();
    String requestJson = JsonUtils.changeFieldValueJsonPath(requestAllFields, field, value);

    api.postCases(requestJson)
        .is400WithErrorScheme()
        .containsError(error(CE014).invalidParameter(field).supportedValues(expectedValues));
  }

  @Test(description = "Cases response when field doesn't pass data list validation")
  public void casesWithInvalidDataListValue() {

    String requestBody = PostCasesData.getRequestMultipleObjects();

    requestBody = JsonUtils.changeFieldValueJsonPath(requestBody, INCIDENT_COUNTRY_CODE, "QQ");

    api.postCases(requestBody)
        .is400WithErrorScheme()
        .containsErrors(
            error(CE029)
                .invalidParameter(INCIDENT_COUNTRY_CODE)
                .validationRule(VR_NO_MATCH_IN_DATA_LIST));
  }

  @Test(description = "Case response when optional parameter has empty value")
  public void caseWhenOptionalFieldHasEmptyValue() {

    String requestBody = PostCasesData.getRequestMultipleObjects();

    requestBody = JsonUtils.changeFieldValueJsonPath(requestBody, BP_CASE_NUMBER, "");

    api.postCases(requestBody)
        .is400WithErrorScheme()
        .containsError(
            error(CE004)
                .invalidParameter(BP_CASE_NUMBER)
                .validationRule(String.format(VR_MIN_CHARS, 1)));
  }

  @Test(
      description =
          "Cases response when email parameter has exceeded max length value + incorrect format")
  public void casesWhenEmailHasExceededValueAndHasIncorrectFormat() {

    String requestAllFields = PostCasesData.getRequestMultipleObjects();
    String randomEmailPath = PostCasesData.getRandomInvolvedArrayItem(EMAIL);
    String requestJson =
        JsonUtils.changeFieldValueJsonPath(
            requestAllFields, randomEmailPath, generateRandomString(100) + "gmail.com");

    api.postCases(requestJson)
        .is400WithErrorScheme()
        .containsErrors(
            error(CE004).validationRule(randomEmailPath, String.format(VR_MAX_CHARS, 100)),
            error(CE004).validationRule(randomEmailPath, VALIDATION_RULE_EMAIL));
  }

  @Test(description = "Cases response when contract number doesn't exist")
  public void casesWithNotExistingContractNumber() {
    String requestAllFields = PostCasesData.getRequestAllFields();

    String requestJson =
        JsonUtils.changeFieldValueJsonPath(
            requestAllFields,
            CasesFields.AZ_CORPORATE_CONTRACT_NUMBER,
            INVALID_AZ_CORPORATE_CONTRACT_NUMBER);

    api.postCases(requestJson)
        .is400WithErrorScheme()
        .containsError(
            error(CE005)
                .validationRule(
                    CasesFields.AZ_CORPORATE_CONTRACT_NUMBER, CORPORATE_CONTRACT_NUMBER_NOT_EXIST));
  }

  @Test(
      description = "Case response when datalist fields has empty value",
      dataProvider = "getDatalistFieldsWithEmptyValue",
      dataProviderClass = PostCasesData.class)
  public void caseWhenRequiredDatalistFieldsHasEmptyValue(String field, String value) {
    String requestAllFields = PostCasesData.getRequestMultipleObjects();

    String requestJson = JsonUtils.changeFieldValueJsonPath(requestAllFields, field, value);

    api.postCases(requestJson)
        .is400WithErrorScheme()
        .containsError(
            error(CE004).invalidParameter(field).validationRule(String.format(VR_MIN_CHARS, 2)));
  }
}
