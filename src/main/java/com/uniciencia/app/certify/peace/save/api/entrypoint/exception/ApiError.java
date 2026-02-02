package com.uniciencia.app.certify.peace.save.api.entrypoint.exception;

import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class ApiError {

  String error;

  String message;

  Integer status;

  String messageDetail;
}
