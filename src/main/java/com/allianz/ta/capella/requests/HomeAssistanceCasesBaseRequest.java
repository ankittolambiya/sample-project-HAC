package com.allianz.ta.capella.requests;

import com.allianz.requests.BFIRequest;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
public class HomeAssistanceCasesBaseRequest extends BFIRequest {

  public HomeAssistanceCasesBaseRequest() {
    super("home_cases_username", "home_cases_password");
  }

  static class Endpoints {
    protected static final String RESOURCE_PATH = "/Home/AssistanceCases/1.0";
    protected static final String CASES = RESOURCE_PATH + "/cases";
    protected static final String AZ_CASE_NUMBER = CASES + "/%s";
  }
}
