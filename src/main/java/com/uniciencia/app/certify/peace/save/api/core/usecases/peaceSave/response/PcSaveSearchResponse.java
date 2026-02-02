package com.uniciencia.app.certify.peace.save.api.core.usecases.peaceSave.response;

import lombok.*;

@Builder
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class PcSaveSearchResponse {

    String certificateNumber;
    String universityName;
    String studentFullName;
    String studentIdentification;
    String creditQuantity;
    String creditUnitValue;
    String totalPaidAmount;
    String academicSemester;
    String paymentDate;
    String issueDate;
    String paymentMethod;
}
