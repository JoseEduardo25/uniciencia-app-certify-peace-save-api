package com.uniciencia.app.certify.peace.save.api.core.usecases.peaceSave.request;

public record PcSaveSearchRequest(
        String productName,
        String clientIdentifier
) {
}
