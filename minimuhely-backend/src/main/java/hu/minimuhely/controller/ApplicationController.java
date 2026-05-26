package hu.minimuhely.controller;

import hu.minimuhely.model.WorkshopApplication;
import hu.minimuhely.service.WorkshopApplicationService;
import jakarta.validation.Valid;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/applications")
public class ApplicationController {

    private final WorkshopApplicationService applicationService;

    public ApplicationController(WorkshopApplicationService applicationService) {
        this.applicationService = applicationService;
    }

    @GetMapping
    public List<WorkshopApplication> getAllApplications() {
        return applicationService.getAllApplications();
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Map<String, Object>> createApplication(
            @Valid @RequestBody WorkshopApplication application) {
        WorkshopApplication savedApplication = applicationService.saveApplication(application);

        Map<String, Object> response = new LinkedHashMap<>();
        response.put("success", true);
        response.put("message", "Jelentkezés rögzítve.");
        response.put("application", savedApplication);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
