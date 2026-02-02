package com.uniciencia.app.certify.peace.save.api.integration.utils;

import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalAccessor;
import java.util.Locale;

@Component
public class CertificationDataFormatter {

    public boolean validateBoolean(Boolean value) {
        return value != null && value;
    }

    public String validateString(String value) {
        if (value == null || value.isEmpty() || value.isBlank())
            return "-";
        else
            return value;
    }

    public String validateAndConvertTemporalAccessor(TemporalAccessor temporal) {
        if (temporal != null)
            return formatTemporalAccessor(temporal);
        else
            return "-";
    }

    public String validateAndConvertBigDecimal(BigDecimal value) {
        if (value == null || value.equals(BigDecimal.ZERO))
            return "0";
        else
            return formatBigDecimal(value);
    }

    public String formatTemporalAccessor(TemporalAccessor date ) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MMM-yyyy", Locale.forLanguageTag("es"));
        return formatter.format(date);
    }

    public String addMilesDots(String number) {
        DecimalFormatSymbols simbols = new DecimalFormatSymbols();
        simbols.setGroupingSeparator('.');
        simbols.setDecimalSeparator(',');
        return new DecimalFormat("#,###.###", simbols).format(new BigDecimal(number));
    }

    public String formatBigDecimal(BigDecimal value) {
        return addMilesDots(value.stripTrailingZeros().toPlainString());
    }
}
