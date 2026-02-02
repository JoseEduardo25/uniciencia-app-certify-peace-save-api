package com.uniciencia.app.certify.peace.save.api.core.usecases.template;

import com.uniciencia.app.certify.peace.save.api.core.usecases.template.request.TemplateRequest;
import com.uniciencia.app.certify.peace.save.api.core.usecases.template.response.TemplateResponse;
import lombok.extern.log4j.Log4j2;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.stream.Collectors;

@Component
@Log4j2
public class TemplateBusiness {

    public TemplateResponse findTemplate(TemplateRequest request) {
        var start = System.currentTimeMillis();
        try {
            ClassPathResource resource = new ClassPathResource("plantillas/" + request.version() + ".html");
            InputStream inputStream = resource.getInputStream();
            BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8));
            String html = reader.lines().collect(Collectors.joining("\n"));
            String base64EncodedHtml = Base64.getEncoder().encodeToString(html.getBytes());
            return new TemplateResponse(base64EncodedHtml);
        } catch (IOException e) {
            throw new RuntimeException(e);
        } finally {
            var end = System.currentTimeMillis();
            log.info("\nPetición: /template" +
                    "\nTiempo: " + (end - start) + " ms");
        }
    }

}
