package hu.minimuhely.controller;

import hu.minimuhely.model.Workshop;
import org.springframework.web.bind.annotation.RequestParam;
import hu.minimuhely.service.WorkshopService;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/workshops")
public class WorkshopController {

    private final WorkshopService workshopService;

    public WorkshopController(WorkshopService workshopService) {
        this.workshopService = workshopService;
    }

    @GetMapping
    public List<Workshop> getAllWorkshops(
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String search) {

        if (category != null && !category.isBlank()) {
            return workshopService.getWorkshopsByCategory(category);
        }

        if (search != null && !search.isBlank()) {
            return workshopService.searchWorkshops(search);
        }

        return workshopService.getAllWorkshops();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Workshop> getWorkshopById(@PathVariable Long id) {
        Workshop workshop = workshopService.getWorkshopById(id);

        if (workshop == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(workshop);
    }
}
