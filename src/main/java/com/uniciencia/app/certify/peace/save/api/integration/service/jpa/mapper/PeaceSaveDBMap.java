package com.uniciencia.app.certify.peace.save.api.integration.service.jpa.mapper;

import com.uniciencia.app.certify.peace.save.api.core.usecases.peaceSave.response.PcSaveSearchResponse;
import com.uniciencia.app.certify.peace.save.api.integration.service.jpa.entity.sql.PeaceSaveHeaderEntity;
import org.springframework.stereotype.Component;

@Component
public class PeaceSaveDBMap {

    public PcSaveSearchResponse toDomainSearch(PeaceSaveHeaderEntity entity) {

        if (entity == null) {
            return null;
        }

        return PcSaveSearchResponse.builder()
                .certificateNumber(entity.getCertificateNumber())
                .universityName(entity.getUniversityName())
                .studentFullName(entity.getStudentFullName())
                .studentIdentification(entity.getStudentIdentification())
                .creditQuantity(entity.getCreditQuantity())
                .creditUnitValue(entity.getCreditUnitValue())
                .totalPaidAmount(entity.getTotalPaidAmount())
                .academicSemester(entity.getAcademicSemester())
                .paymentDate(entity.getPaymentDate())
                .issueDate(entity.getIssueDate())
                .paymentMethod(entity.getPaymentMethod())
                .build();
    }
}
