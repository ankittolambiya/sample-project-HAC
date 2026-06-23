package com.allianz.ta.capella.data;

import static com.allianz.constants.requestenums.PatchOperation.REPLACE;
import static com.allianz.ta.capella.data.constants.CasesModPatchPath.BP_CASE_NUMBER;
import static com.allianz.ta.capella.data.constants.HomeCaseValidationRules.VR_MAX_CHARS;
import static com.allianz.ta.capella.data.constants.HomeCaseValidationRules.VR_MIN_CHARS;
import static com.allianz.ta.capella.data.constants.PatchCasesParameters.OP;
import static com.allianz.ta.capella.data.constants.PatchCasesParameters.PATH;
import static com.allianz.ta.capella.data.constants.PatchCasesParameters.VALUE;
import static com.allianz.utils.StringUtils.generateRandomString;

import com.allianz.model.jsonpatch.JsonPatchRequestModel;
import com.allianz.utils.ListUtils;
import org.testng.annotations.DataProvider;

public class PatchCasesData {

  public static final String INVALID_AZ_CASE_NUMBER = "202600113504000";
  public static final String AZ_CASE_NUMBER_NOT_FOUND = "20211044900";

  public static JsonPatchRequestModel getValidBpCaseNumberPatchRequestModel() {
    return new JsonPatchRequestModel(
        BP_CASE_NUMBER.getPath(),
        ListUtils.getRandomObject(BP_CASE_NUMBER.getAvailableOperations()),
        generateRandomString(20));
  }

  @DataProvider
  public static Object[][] getModelsWithMissingRequiredParameter() {
    return new Object[][] {
      {new JsonPatchRequestModel(null, REPLACE, "JLR-DE-20250417-0002"), String.format(PATH, 0)},
      {
        new JsonPatchRequestModel(BP_CASE_NUMBER.getPath(), null, "JLR-DE-20250417-0001"),
        String.format(OP, 0)
      },
      {new JsonPatchRequestModel(BP_CASE_NUMBER.getPath(), REPLACE, null), String.format(VALUE, 0)},
    };
  }

  @DataProvider
  public static Object[][] getInvalidBpCaseNumberValueLength() {
    return new Object[][] {
      {
        new JsonPatchRequestModel(BP_CASE_NUMBER.getPath(), REPLACE, ""),
        String.format(VR_MIN_CHARS, 1)
      },
      {
        new JsonPatchRequestModel(BP_CASE_NUMBER.getPath(), REPLACE, generateRandomString(3601)),
        String.format(VR_MAX_CHARS, 3600)
      },
    };
  }

  @DataProvider
  public static Object[][] getBpCaseNumberValidValues() {
    return new Object[][] {
      {new JsonPatchRequestModel(BP_CASE_NUMBER.getPath(), REPLACE, "JLR-DE-20250418-0006")},
      {new JsonPatchRequestModel(BP_CASE_NUMBER.getPath(), REPLACE, generateRandomString(1))},
      {new JsonPatchRequestModel(BP_CASE_NUMBER.getPath(), REPLACE, generateRandomString(3600))},
    };
  }
}
