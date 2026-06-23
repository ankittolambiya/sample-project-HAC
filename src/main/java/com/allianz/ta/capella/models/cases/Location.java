package com.allianz.ta.capella.models.cases;

import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import lombok.With;

@EqualsAndHashCode
@ToString
@AllArgsConstructor
@With
public class Location {

  public String countryCode;
  public String city;
  public String street;
  public String streetNumber;
  public String postCode;
}
