package com.uniciencia.app.certify.peace.save.api.core.constant;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class ErrorInfo {
  private Type type;
  private String code;

  public enum Type {
    CONFLICT_ERROR,
    CLIENT_ERROR,
    SERVER_ERROR
  }
}
