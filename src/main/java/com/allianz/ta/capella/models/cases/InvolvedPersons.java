package com.allianz.ta.capella.models.cases;

import java.util.List;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@EqualsAndHashCode
@ToString
public class InvolvedPersons {

  public List<String> roles;
  public String firstName;
  public String lastName;
  public String genderIdentity;
  public List<Emails> emails;
  public List<Addresses> addresses;
  public List<PhoneNumbers> phoneNumbers;
}
