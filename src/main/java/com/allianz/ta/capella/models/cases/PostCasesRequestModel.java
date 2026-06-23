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
public class PostCasesRequestModel {

  public String azCorporateContractNumber;
  public String productCode;
  public String bpCaseNumber;
  public String caseCreationDate;
  public String deviceModel;
  public Incident incident;
  public List<InvolvedPersons> involvedPersons;
  public List<Properties> properties;
}
