package com.uniciencia.app.certify.peace.save.api.entrypoint;

import com.uniciencia.app.certify.peace.save.api.core.usecases.peaceSave.PeaceSaveBusiness;
import com.uniciencia.app.certify.peace.save.api.core.usecases.peaceSave.request.PcSaveSearchRequest;
import com.uniciencia.app.certify.peace.save.api.core.usecases.peaceSave.response.PcSaveSearchResponse;
import com.uniciencia.app.certify.peace.save.api.core.usecases.template.TemplateBusiness;
import com.uniciencia.app.certify.peace.save.api.core.usecases.template.request.TemplateRequest;
import com.uniciencia.app.certify.peace.save.api.core.usecases.template.response.TemplateResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequiredArgsConstructor
@RequestMapping("/ps")
public class PeaceSaveController {

    @Autowired
    private PeaceSaveBusiness statementBusiness;
    @Autowired
    private TemplateBusiness templateBusiness;

    @PostMapping("/search")
    public ResponseEntity<PcSaveSearchResponse> searchPeaceSave(@RequestBody PcSaveSearchRequest request) {
        return ResponseEntity.ok(statementBusiness.peaceSaveInformation(request));
    }

    @PostMapping("/template")
    public ResponseEntity<TemplateResponse> pickUpATemplate(@RequestBody TemplateRequest request) {
        return ResponseEntity.ok(templateBusiness.findTemplate(request));
    }
}
