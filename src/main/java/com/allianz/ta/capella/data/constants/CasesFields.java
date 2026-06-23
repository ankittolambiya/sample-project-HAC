package com.allianz.ta.capella.data.constants;

public class CasesFields {

  public static final String AZ_CORPORATE_CONTRACT_NUMBER = "azCorporateContractNumber";
  public static final String PRODUCT_CODE = "productCode";
  public static final String BP_CASE_NUMBER = "bpCaseNumber";
  public static final String CASE_CREATION_DATE = "caseCreationDate";
  public static final String DEVICE_MODEL = "deviceModel";
  public static final String INCIDENT = "incident";

  public static final String INCIDENT_TYPE = "incident.incidentType";
  public static final String INCIDENT_FAULTS = "incident.incidentFaults";
  public static final String INCIDENT_FAULT = "incident.incidentFaults[%d]";
  public static final String LOCATION = "incident.location";

  public static final String INCIDENT_COUNTRY_CODE = "incident.location.countryCode";
  public static final String INCIDENT_CITY = "incident.location.city";
  public static final String INCIDENT_STREET = "incident.location.street";
  public static final String INCIDENT_STREET_NUMBER = "incident.location.streetNumber";
  public static final String INCIDENT_POST_CODE = "incident.location.postCode";

  public static final String INVOLVED_PERSONS = "involvedPersons";
  public static final String FIRST_NAME = "involvedPersons[%d].firstName";
  public static final String LAST_NAME = "involvedPersons[%d].lastName";
  public static final String ROLES = "involvedPersons[%d].roles";
  public static final String ROLE = "involvedPersons[%d].roles[%d]";
  public static final String GENDER = "involvedPersons[%d].genderIdentity";
  public static final String EMAILS = "involvedPersons[%d].emails";
  public static final String EMAIL = "involvedPersons[%d].emails[%d].email";
  public static final String PHONE_NUMBERS = "involvedPersons[%d].phoneNumbers";
  public static final String PHONE_NUMBER = "involvedPersons[%d].phoneNumbers[%d].phoneNumber";
  public static final String PHONE_NUMBER_TYPE =
      "involvedPersons[%d].phoneNumbers[%d].phoneNumberType";
  public static final String INVOLVED_ADDRESSES = "involvedPersons[%d].addresses";
  public static final String INVOLVED_COUNTRY_CODE =
      "involvedPersons[%d].addresses[%d].countryCode";
  public static final String INVOLVED_CITY = "involvedPersons[%d].addresses[%d].city";
  public static final String INVOLVED_STREET = "involvedPersons[%d].addresses[%d].street";
  public static final String INVOLVED_STREET_NUMBER =
      "involvedPersons[%d].addresses[%d].streetNumber";
  public static final String INVOLVED_POST_CODE = "involvedPersons[%d].addresses[%d].postCode";

  public static final String PROPERTIES = "properties";
  public static final String PROPERTY_TYPE = "properties[%d].propertyType";
  public static final String PROPERTY_CODE = "properties[%d].propertyCode";
  public static final String BUILDING_CATEGORY = "properties[%d].buildingCategory";
  public static final String SERVICE_DESCRIPTION = "properties[%d].serviceDescription";
}
