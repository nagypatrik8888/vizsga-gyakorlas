package hu.minimuhely.model;

public class Workshop {

    private Long id;
    private String name;
    private String category;
    private String description;
    private Integer durationMinutes;
    private Integer priceHuf;
    private Integer capacity;

    public Workshop(Long id, String name, String category, String description,
                    Integer durationMinutes, Integer priceHuf, Integer capacity) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.description = description;
        this.durationMinutes = durationMinutes;
        this.priceHuf = priceHuf;
        this.capacity = capacity;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public String getDescription() {
        return description;
    }

    public Integer getDurationMinutes() {
        return durationMinutes;
    }

    public Integer getPriceHuf() {
        return priceHuf;
    }

    public Integer getCapacity() {
        return capacity;
    }
}