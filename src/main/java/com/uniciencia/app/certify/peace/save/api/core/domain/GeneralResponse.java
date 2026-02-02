package com.uniciencia.app.certify.peace.save.api.core.domain;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Value;

@Value
@Builder
@AllArgsConstructor
public class GeneralResponse {
    int status;
    String message;
    Object body;
}
