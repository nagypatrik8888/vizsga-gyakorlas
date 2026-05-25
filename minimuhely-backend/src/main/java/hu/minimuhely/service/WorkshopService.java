package hu.minimuhely.service;

import hu.minimuhely.model.Workshop;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class WorkshopService {

    private final List<Workshop> workshops = new ArrayList<>();

    public WorkshopService() {
        workshops.add(new Workshop(
                1L,
                "Weboldal készítés alapok",
                "Programozás",
                "Megtanulod a HTML és CSS alapjait, és elkészíted az első saját weboldaladat.",
                180,
                9990,
                12
        ));

        workshops.add(new Workshop(
                2L,
                "JavaScript kezdőknek",
                "Programozás",
                "Interaktív weboldalak készítése egyszerű JavaScript példákon keresztül.",
                240,
                12990,
                10
        ));

        workshops.add(new Workshop(
                3L,
                "UI/UX design alapok",
                "Design",
                "Megismered a felhasználóbarát felületek tervezésének alapelveit.",
                120,
                7990,
                14
        ));

        workshops.add(new Workshop(
                4L,
                "Fotózás telefonnal",
                "Művészet",
                "Tippek és technikák jobb képek készítéséhez okostelefonnal.",
                150,
                6990,
                16
        ));

        workshops.add(new Workshop(
                5L,
                "Vállalkozás indítás alapok",
                "Business",
                "Áttekintjük, hogyan lehet egy ötletből működő vállalkozást építeni.",
                300,
                14990,
                8
        ));

        workshops.add(new Workshop(
                6L,
                "Prezentációs technikák",
                "Business",
                "Megtanulod, hogyan adj elő magabiztosan és érthetően közönség előtt.",
                180,
                8990,
                12
        ));
    }

    public List<Workshop> getAllWorkshops() {
        return workshops;
    }

    public Workshop getWorkshopById(Long id) {
        for (Workshop workshop : workshops) {
            if (workshop.getId().equals(id)) {
                return workshop;
            }
        }

        return null;
    }
    public List<String> getCategories() {
        List<String> categories = new ArrayList<>();

        for (Workshop workshop : workshops) {
            if (!categories.contains(workshop.getCategory())) {
                categories.add(workshop.getCategory());
            }
        }

        return categories;
    }

    public List<Workshop> getWorkshopsByCategory(String category) {
        List<Workshop> result = new ArrayList<>();

        for (Workshop workshop : workshops) {
            if (workshop.getCategory().equalsIgnoreCase(category)) {
                result.add(workshop);
            }
        }

        return result;
    }

    public List<Workshop> searchWorkshops(String search) {
        List<Workshop> result = new ArrayList<>();
        String searchLower = search.toLowerCase();

        for (Workshop workshop : workshops) {
            String nameLower = workshop.getName().toLowerCase();
            String descriptionLower = workshop.getDescription().toLowerCase();

            if (nameLower.contains(searchLower)
                    || descriptionLower.contains(searchLower)) {
                result.add(workshop);
            }
        }

        return result;
    }
}
