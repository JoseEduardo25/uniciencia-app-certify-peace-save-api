package com.uniciencia.app.certify.peace.save.api.core.util;

import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

@Component
public class Utils {

   public String convertToSnakeCase(String value) {
    return value.replaceAll("(.)(\\p{Upper})", "$1_$2").toLowerCase();
  }

  public LocalDate getStringToDate(String dateInString) {
    try {
      DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
      LocalDate dateParse = LocalDate.parse(dateInString,formatter);

      return dateParse;
    }catch (Exception e){
      return LocalDate.parse("1900-01-01");
    }
  }
}
