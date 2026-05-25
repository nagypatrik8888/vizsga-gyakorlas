package hu.minimuhely.controller;

import hu.minimuhely.service.WorkshopService;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {

    private final WorkshopService workshopService;

    public CategoryController(WorkshopService workshopService) {
        this.workshopService = workshopService;
    }

    @GetMapping
    public List<String> getCategories() {
        return workshopService.getCategories();
    }
}