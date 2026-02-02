package com.uniciencia.app.certify.peace.save.api.integration.service.jpa.entity.sql;

import lombok.*;
import javax.persistence.*;
import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "CERTS.dbo.certificados_paz_y_salvo")
public class PeaceSaveHeaderEntity {

    @EmbeddedId
    private PeaceSaveHeaderPK id;

    @Column(name = "numero_certificado", insertable = false, updatable = false)
    private String certificateNumber;

    @Column(name = "nombre_universidad")
    private String universityName;

    @Column(name = "nombre_estudiante")
    private String studentFullName;

    @Column(name = "cedula_estudiante")
    private String studentIdentification;

    @Column(name = "cantidad_creditos")
    private String creditQuantity;

    @Column(name = "valor_por_credito")
    private String creditUnitValue;

    @Column(name = "total_pagado")
    private String totalPaidAmount;

    @Column(name = "semestre_a_cursar")
    private String academicSemester;

    @Column(name = "fecha_pago")
    private String paymentDate;

    @Column(name = "fecha_emision")
    private String issueDate;

    @Column(name = "medio_de_pago")
    private String paymentMethod;


    @Embeddable
    @NoArgsConstructor
    @AllArgsConstructor
    @Getter
    @EqualsAndHashCode
    @Builder
    public static class PeaceSaveHeaderPK implements Serializable {

        @Column(name = "numero_certificado")
        private String certificateNumber;

        @Transient
        private Long internalSequence;
    }
}
