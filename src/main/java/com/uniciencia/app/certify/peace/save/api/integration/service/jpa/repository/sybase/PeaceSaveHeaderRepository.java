package com.uniciencia.app.certify.peace.save.api.integration.service.jpa.repository.sybase;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.uniciencia.app.certify.peace.save.api.integration.service.jpa.entity.sql.PeaceSaveHeaderEntity;
import com.uniciencia.app.certify.peace.save.api.integration.service.jpa.entity.sql.PeaceSaveHeaderEntity.PeaceSaveHeaderPK;

public interface PeaceSaveHeaderRepository
        extends JpaRepository<PeaceSaveHeaderEntity, PeaceSaveHeaderPK> {

    @Query(value = """
            SELECT *
            FROM certificados_paz_y_salvo tcecep
            WHERE tcecep.nombre_universidad LIKE :universityName
              AND tcecep.cedula_estudiante LIKE :studentIdentification
            """,
            nativeQuery = true)
    PeaceSaveHeaderEntity findByUniversityAndStudent(
            @Param("universityName") String universityNameString,
            @Param("studentIdentification") String studentIdentificationString);
}
