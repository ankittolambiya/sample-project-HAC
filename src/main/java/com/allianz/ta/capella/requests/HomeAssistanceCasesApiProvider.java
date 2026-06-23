package com.allianz.ta.capella.requests;

import com.allianz.requests.IRequestProvider;

public class HomeAssistanceCasesApiProvider implements IRequestProvider {

  public PostCasesRequest getCasesRequest() {
    return getRequest(new PostCasesRequest());
  }

  public PatchCasesRequest getModifyCasesRequest() {
    return getRequest(new PatchCasesRequest());
  }
}
