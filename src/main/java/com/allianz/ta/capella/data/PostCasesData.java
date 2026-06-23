package com.allianz.ta.capella.data;

import static com.allianz.ta.capella.data.constants.CasesFields.AZ_CORPORATE_CONTRACT_NUMBER;
import static com.allianz.ta.capella.data.constants.CasesFields.BP_CASE_NUMBER;
import static com.allianz.ta.capella.data.constants.CasesFields.BUILDING_CATEGORY;
import static com.allianz.ta.capella.data.constants.CasesFields.DEVICE_MODEL;
import static com.allianz.ta.capella.data.constants.CasesFields.EMAIL;
import static com.allianz.ta.capella.data.constants.CasesFields.FIRST_NAME;
import static com.allianz.ta.capella.data.constants.CasesFields.GENDER;
import static com.allianz.ta.capella.data.constants.CasesFields.INCIDENT;
import static com.allianz.ta.capella.data.constants.CasesFields.INCIDENT_CITY;
import static com.allianz.ta.capella.data.constants.CasesFields.INCIDENT_COUNTRY_CODE;
import static com.allianz.ta.capella.data.constants.CasesFields.INCIDENT_FAULT;
import static com.allianz.ta.capella.data.constants.CasesFields.INCIDENT_FAULTS;
import static com.allianz.ta.capella.data.constants.CasesFields.INCIDENT_POST_CODE;
import static com.allianz.ta.capella.data.constants.CasesFields.INCIDENT_STREET;
import static com.allianz.ta.capella.data.constants.CasesFields.INCIDENT_STREET_NUMBER;
import static com.allianz.ta.capella.data.constants.CasesFields.INCIDENT_TYPE;
import static com.allianz.ta.capella.data.constants.CasesFields.INVOLVED_CITY;
import static com.allianz.ta.capella.data.constants.CasesFields.INVOLVED_COUNTRY_CODE;
import static com.allianz.ta.capella.data.constants.CasesFields.INVOLVED_PERSONS;
import static com.allianz.ta.capella.data.constants.CasesFields.INVOLVED_POST_CODE;
import static com.allianz.ta.capella.data.constants.CasesFields.INVOLVED_STREET;
import static com.allianz.ta.capella.data.constants.CasesFields.INVOLVED_STREET_NUMBER;
import static com.allianz.ta.capella.data.constants.CasesFields.LAST_NAME;
import static com.allianz.ta.capella.data.constants.CasesFields.LOCATION;
import static com.allianz.ta.capella.data.constants.CasesFields.PHONE_NUMBER;
import static com.allianz.ta.capella.data.constants.CasesFields.PHONE_NUMBERS;
import static com.allianz.ta.capella.data.constants.CasesFields.PHONE_NUMBER_TYPE;
import static com.allianz.ta.capella.data.constants.CasesFields.PRODUCT_CODE;
import static com.allianz.ta.capella.data.constants.CasesFields.PROPERTIES;
import static com.allianz.ta.capella.data.constants.CasesFields.PROPERTY_CODE;
import static com.allianz.ta.capella.data.constants.CasesFields.PROPERTY_TYPE;
import static com.allianz.ta.capella.data.constants.CasesFields.SERVICE_DESCRIPTION;
import static com.allianz.utils.DataUtils.buildEnvPath;

import com.allianz.constants.requestenums.Genders;
import com.allianz.constants.requestenums.PhoneTypes;
import com.allianz.ta.capella.data.constants.BuildingCategory;
import com.allianz.ta.capella.data.constants.PropertyCode;
import com.allianz.ta.capella.data.constants.PropertyType;
import com.allianz.utils.JsonUtils;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import org.testng.annotations.DataProvider;

public class PostCasesData {

  public static final String INVALID_AZ_CORPORATE_CONTRACT_NUMBER = "SA123456789";

  private static final String REQUEST_ONLY_REQUIRED_FIELDS_JSON_PATH =
      buildEnvPath("src/main/resources/data/CasesRequestOnlyRequiredFields.json");
  private static final String REQUEST_ALL_FIELDS_JSON_PATH =
      buildEnvPath("src/main/resources/data/CasesRequestAllFields.json");
  private static final String REQUEST_MULTIPLE_OBJECTS_ARRAY_JSON_PATH =
      buildEnvPath("src/main/resources/data/CasesRequestMultipleObjectsArray.json");

  private static final int INVOLVED_PERSONS_ARRAY_SIZE =
      JsonUtils.getJsonArraySizeJsonPath(getRequestMultipleObjects(), INVOLVED_PERSONS);
  private static final int INCIDENT_FAULTS_ARRAY_SIZE =
      JsonUtils.getJsonArraySizeJsonPath(getRequestMultipleObjects(), INCIDENT_FAULTS);
  private static final Random random = new Random();

  public static String getRequestOnlyRequiredFields() {
    return JsonUtils.extractFromFile(REQUEST_ONLY_REQUIRED_FIELDS_JSON_PATH);
  }

  public static String getRequestAllFields() {
    return JsonUtils.extractFromFile(REQUEST_ALL_FIELDS_JSON_PATH);
  }

  public static String getRequestMultipleObjects() {
    return JsonUtils.extractFromFile(REQUEST_MULTIPLE_OBJECTS_ARRAY_JSON_PATH);
  }

  public static String getRandomIncidentFaultPath() {
    return String.format(INCIDENT_FAULT, random.nextInt(INCIDENT_FAULTS_ARRAY_SIZE));
  }

  public static String getRandomInvolvedObject(String path) {
    return String.format(path, random.nextInt(INVOLVED_PERSONS_ARRAY_SIZE));
  }

  public static String getRandomInvolvedArrayItem(String path) {
    int randomPersonIndex = random.nextInt(INVOLVED_PERSONS_ARRAY_SIZE);
    String arrayPath = String.format(path.substring(0, path.lastIndexOf('[')), randomPersonIndex);
    int randomArrayItemIndex =
        random.nextInt(JsonUtils.getJsonArraySizeJsonPath(getRequestMultipleObjects(), arrayPath));
    return String.format(path, randomPersonIndex, randomArrayItemIndex);
  }

  @DataProvider
  public static Iterator<String> getRequiredFields() {
    return List.of(
            AZ_CORPORATE_CONTRACT_NUMBER,
            INCIDENT,
            INCIDENT_TYPE,
            LOCATION,
            INCIDENT_COUNTRY_CODE,
            INVOLVED_PERSONS,
            getRandomInvolvedObject(PHONE_NUMBERS),
            getRandomInvolvedArrayItem(PHONE_NUMBER),
            getRandomInvolvedObject(FIRST_NAME),
            getRandomInvolvedObject(LAST_NAME),
            PROPERTIES,
            getRandomInvolvedObject(PROPERTY_TYPE))
        .iterator();
  }

  @DataProvider
  public static Object[][] geFieldsWithMaxLength() {
    return new Object[][] {
      {AZ_CORPORATE_CONTRACT_NUMBER, 11},
      {PRODUCT_CODE, 1000},
      {BP_CASE_NUMBER, 3600},
      {DEVICE_MODEL, 1000},
      {String.format(INCIDENT_TYPE, 0), 5},
      {getRandomIncidentFaultPath(), 5},
      {String.format(INCIDENT_COUNTRY_CODE, 0), 2},
      {INCIDENT_CITY, 60},
      {INCIDENT_STREET, 100},
      {INCIDENT_POST_CODE, 10},
      {INCIDENT_STREET_NUMBER, 10},
      {String.format(getRandomInvolvedObject(FIRST_NAME), 0), 90},
      {String.format(getRandomInvolvedObject(LAST_NAME), 0), 150},
      {String.format(getRandomInvolvedArrayItem(EMAIL), 1), 100},
      {String.format(getRandomInvolvedArrayItem(INVOLVED_COUNTRY_CODE), 0), 2},
      {String.format(getRandomInvolvedArrayItem(INVOLVED_CITY), 0), 60},
      {String.format(getRandomInvolvedArrayItem(INVOLVED_STREET), 0), 100},
      {String.format(getRandomInvolvedArrayItem(INVOLVED_POST_CODE), 0), 10},
      {String.format(getRandomInvolvedArrayItem(INVOLVED_STREET_NUMBER), 0), 10},
      {String.format(SERVICE_DESCRIPTION, 0), 65},
    };
  }

  @DataProvider
  public static Object[][] getRequiredStringFieldsWithEmptyValue() {
    return new Object[][] {
      {AZ_CORPORATE_CONTRACT_NUMBER, ""},
      {INCIDENT_TYPE, ""},
      {getRandomInvolvedObject(FIRST_NAME), ""},
      {getRandomInvolvedObject(LAST_NAME), ""},
    };
  }

  @DataProvider
  public static Object[][] getRequiredArrayFieldsWithEmptyValue() {
    return new Object[][] {
      {INVOLVED_PERSONS, "[]"},
      {getRandomInvolvedObject(PHONE_NUMBERS), "[]"}
    };
  }

  @DataProvider
  public static Object[][] getFieldsWithUnsupportedValue() {
    return new Object[][] {
      {String.format(getRandomInvolvedObject(GENDER), 0), "QQ", Genders.values()},
      {getRandomInvolvedArrayItem(PHONE_NUMBER_TYPE), "QQ", PhoneTypes.values()},
      {String.format(getRandomInvolvedObject(PROPERTY_TYPE), 0), "QQ", PropertyType.values()},
      {String.format(getRandomInvolvedObject(PROPERTY_CODE), 0), "QQ", PropertyCode.values()},
      {
        String.format(getRandomInvolvedObject(BUILDING_CATEGORY), 0),
        "QQ",
        BuildingCategory.values()
      }
    };
  }

  @DataProvider
  public static Object[][] getDatalistFieldsWithEmptyValue() {
    return new Object[][] {
      {INCIDENT_COUNTRY_CODE, ""},
      {String.format(getRandomInvolvedArrayItem(INVOLVED_COUNTRY_CODE), 0), ""}
    };
  }
}
