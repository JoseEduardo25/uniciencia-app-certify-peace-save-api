package com.uniciencia.app.certify.peace.save.api.core.usecases.peaceSave;

import com.uniciencia.app.certify.peace.save.api.core.usecases.peaceSave.request.PcSaveSearchRequest;
import com.uniciencia.app.certify.peace.save.api.core.usecases.peaceSave.response.PcSaveSearchResponse;
import com.uniciencia.app.certify.peace.save.api.integration.service.jpa.PeaceSaveDB;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
@Log4j2
public class PeaceSaveBusiness {

    @Autowired
    PeaceSaveDB dbAdapter;

    public PcSaveSearchResponse peaceSaveInformation(PcSaveSearchRequest request) {
        var start = System.currentTimeMillis();
        PcSaveSearchResponse response = dbAdapter.searchPeaceSave(request.productName(), request.clientIdentifier());
        var end = System.currentTimeMillis();
        log.info("Request to search finished in: " + (end - start) + "ms");
        return response;
    }
}
