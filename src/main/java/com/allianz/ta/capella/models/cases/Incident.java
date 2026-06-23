package com.allianz.ta.capella.models.cases;

import java.util.List;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import lombok.With;

@EqualsAndHashCode
@ToString
@AllArgsConstructor
@With
public class Incident {

  public String incidentType;
  public List<String> incidentFaults;
  public Location location;
}
