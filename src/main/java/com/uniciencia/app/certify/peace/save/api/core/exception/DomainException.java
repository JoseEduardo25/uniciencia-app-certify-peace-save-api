package com.uniciencia.app.certify.peace.save.api.core.exception;

import com.uniciencia.app.certify.peace.save.api.core.constant.ErrorInfo;
import lombok.Getter;

public class DomainException extends RuntimeException{

  @Getter
  private final ErrorInfo errorInfo;

  DomainException(final String message, final ErrorInfo errorInfo) {
    super(message);
    this.errorInfo = errorInfo;
  }

  DomainException(final String message, final ErrorInfo errorInfo, final Throwable exception) {
    super(message, exception);
    this.errorInfo = errorInfo;
  }

}
