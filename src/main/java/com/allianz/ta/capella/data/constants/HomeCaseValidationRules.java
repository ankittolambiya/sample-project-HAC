package com.allianz.ta.capella.data.constants;

public class HomeCaseValidationRules {

  private HomeCaseValidationRules() {}

  public static final String VR_MAX_ONE_ARRAY_ITEM = "Max 1 array item";
  public static final String VR_MIN_ARRAY_ITEMS = "Min %d array item(s)";
  public static final String VR_WRONG_TYPE_INTEGER = "Keep the type: integer";
  public static final String VR_WRONG_FORMAT_UUID = "Keep the format: uuid";
  public static final String VR_CONTRACT_VALIDITY_PERIOD =
      "Case creation date must be within contract validity period";
  public static final String VR_WRONG_AZ_CASE_NUMBER_FORMAT = "Must match the pattern";
  public static final String VR_MAX_CHARS = "Max %d character(s)";
  public static final String VR_MIN_CHARS = "Min %d character(s)";
  public static final String VR_ISO_CURRENCY_CODE = "Must be an ISO 4217 currency code";
  public static final String VR_MAX_VALUE_IS = "Maximum value is %d";
  public static final String VR_MIN_VALUE_IS = "Minimum value is %d";
  public static final String VR_NO_MATCH_IN_DATA_LIST = "Must be an ISO 3166-1 Alpha-2 code";
}
