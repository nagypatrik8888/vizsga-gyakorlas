package hu.minimuhely.service;

import hu.minimuhely.model.WorkshopApplication;
import hu.minimuhely.repository.WorkshopApplicationRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class WorkshopApplicationService {

    private final WorkshopApplicationRepository applicationRepository;
    private final WorkshopService workshopService;

    public WorkshopApplicationService(
            WorkshopApplicationRepository applicationRepository,
            WorkshopService workshopService) {
        this.applicationRepository = applicationRepository;
        this.workshopService = workshopService;
    }

    public WorkshopApplication saveApplication(WorkshopApplication application) {
        if (workshopService.getWorkshopById(application.getWorkshopId()) == null) {
            throw new IllegalArgumentException("Nem létező workshop.");
        }

        return applicationRepository.save(application);
    }

    public List<WorkshopApplication> getAllApplications() {
        return applicationRepository.findAll();
    }
}
