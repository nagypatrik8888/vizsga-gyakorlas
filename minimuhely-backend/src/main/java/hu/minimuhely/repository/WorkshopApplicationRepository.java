package hu.minimuhely.repository;

import hu.minimuhely.model.WorkshopApplication;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WorkshopApplicationRepository
        extends JpaRepository<WorkshopApplication, Long> {
}
