package com.allianz.ta.capella.models.cases;

import lombok.EqualsAndHashCode;
import lombok.ToString;

@EqualsAndHashCode
@ToString
public class Addresses {

  public String countryCode;
  public String city;
  public String street;
  public String streetNumber;
  public String postCode;
}
