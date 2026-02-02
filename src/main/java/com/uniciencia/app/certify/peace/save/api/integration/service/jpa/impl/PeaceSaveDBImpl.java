package com.uniciencia.app.certify.peace.save.api.integration.service.jpa.impl;

import com.uniciencia.app.certify.peace.save.api.core.usecases.peaceSave.response.PcSaveSearchResponse;
import com.uniciencia.app.certify.peace.save.api.integration.service.jpa.PeaceSaveDB;
import com.uniciencia.app.certify.peace.save.api.integration.service.jpa.entity.sql.PeaceSaveHeaderEntity;
import com.uniciencia.app.certify.peace.save.api.integration.service.jpa.mapper.PeaceSaveDBMap;
import com.uniciencia.app.certify.peace.save.api.integration.service.jpa.repository.sybase.PeaceSaveHeaderRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class PeaceSaveDBImpl implements PeaceSaveDB {


    private static final Logger logger = LoggerFactory.getLogger(PeaceSaveDBImpl.class);

    @Autowired
    private PeaceSaveHeaderRepository headerRepository;

    @Autowired
    private PeaceSaveDBMap mapper;

    @Override
    public PcSaveSearchResponse searchPeaceSave(String productName, String clientIdentifier) {
        try {
            String universityNameString = (productName == null || productName.isEmpty() || productName.isBlank()) ? "%" : productName;
            String studentIdentificationString = (clientIdentifier == null || clientIdentifier.isEmpty() || clientIdentifier.isBlank()) ? "%" :
                    clientIdentifier.length() == 9 ? clientIdentifier + "%" : clientIdentifier;

            PeaceSaveHeaderEntity entity = headerRepository.findByUniversityAndStudent(universityNameString, studentIdentificationString);
            if (entity == null) {
                logger.warn("No account statement found for productName: {} and clientIdentifier: {}", universityNameString, studentIdentificationString);
                return null;
            }
            return mapper.toDomainSearch(entity);
        } catch (Exception e) {
            logger.error("Error occurred while searching account statement for productName: {} and clientIdentifier: {}", productName, clientIdentifier, e);
            throw new RuntimeException("Error occurred while searching account statement", e);
        }
    }

}
