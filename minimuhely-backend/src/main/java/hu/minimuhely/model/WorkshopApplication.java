package hu.minimuhely.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

@Entity
public class WorkshopApplication {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "A nev megadasa kotelezo.")
    @Size(min = 2, message = "A nev legalabb 2 karakter legyen.")
    private String name;

    @NotBlank(message = "Az email cim megadasa kotelezo.")
    @Email(message = "Ervenyes email cim megadasa kotelezo.")
    private String email;

    @NotNull(message = "A workshop kivalasztasa kotelezo.")
    private Long workshopId;

    @Size(max = 500, message = "Az uzenet legfeljebb 500 karakter lehet.")
    private String message;

    private LocalDateTime createdAt;

    public WorkshopApplication() {
    }

    @PrePersist
    public void setCreatedAtBeforeSave() {
        createdAt = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Long getWorkshopId() {
        return workshopId;
    }

    public void setWorkshopId(Long workshopId) {
        this.workshopId = workshopId;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
