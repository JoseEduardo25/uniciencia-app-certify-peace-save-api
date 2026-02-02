package com.uniciencia.app.certify.peace.save.api.integration.service.jpa;

import com.uniciencia.app.certify.peace.save.api.core.usecases.peaceSave.response.PcSaveSearchResponse;


public interface PeaceSaveDB {

    public PcSaveSearchResponse searchPeaceSave(String productName, String clientIdentifier);
}
  