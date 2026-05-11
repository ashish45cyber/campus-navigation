package com.campus.navigation;

import com.campus.navigation.model.Location;
import com.campus.navigation.model.PathEdge;
import com.campus.navigation.repository.LocationRepository;
import com.campus.navigation.repository.PathEdgeRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class CampusNavigationApplication {

    public static void main(String[] args) {
        SpringApplication.run(CampusNavigationApplication.class, args);
    }

    @Bean
    CommandLineRunner seedDefaultCampusData(LocationRepository locationRepo,
                                             PathEdgeRepository edgeRepo) {
        return args -> {
            if (locationRepo.count() > 0) return;
            System.out.println("Seeding default campus data...");

            locationRepo.save(makeLocation("Main Gate",       "entrance", 100.0, 380.0));
            locationRepo.save(makeLocation("Parking",         "facility", 110.0, 220.0));
            locationRepo.save(makeLocation("Medical Center",  "facility", 160.0, 490.0));
            locationRepo.save(makeLocation("Admin Block",     "admin",    270.0, 290.0));
            locationRepo.save(makeLocation("Staff Room",      "admin",    370.0, 130.0));
            locationRepo.save(makeLocation("Library",         "academic", 410.0, 210.0));
            locationRepo.save(makeLocation("Canteen",         "facility", 310.0, 430.0));
            locationRepo.save(makeLocation("Auditorium",      "facility", 430.0, 410.0));
            locationRepo.save(makeLocation("CS Department",   "academic", 520.0, 290.0));
            locationRepo.save(makeLocation("Mechanical Dept", "academic", 630.0, 170.0));
            locationRepo.save(makeLocation("Electrical Dept", "academic", 630.0, 390.0));
            locationRepo.save(makeLocation("Hostel A",        "hostel",   760.0,  90.0));
            locationRepo.save(makeLocation("Hostel B",        "hostel",   760.0, 460.0));
            locationRepo.save(makeLocation("Sports Ground",   "facility", 860.0, 280.0));

            edgeRepo.save(makeEdge("Main Gate",       "Admin Block",     150));
            edgeRepo.save(makeEdge("Main Gate",       "Medical Center",   80));
            edgeRepo.save(makeEdge("Main Gate",       "Parking",         110));
            edgeRepo.save(makeEdge("Parking",         "Admin Block",     130));
            edgeRepo.save(makeEdge("Admin Block",     "Library",         200));
            edgeRepo.save(makeEdge("Admin Block",     "Canteen",         120));
            edgeRepo.save(makeEdge("Admin Block",     "Staff Room",      190));
            edgeRepo.save(makeEdge("Library",         "Staff Room",      100));
            edgeRepo.save(makeEdge("Library",         "CS Department",   160));
            edgeRepo.save(makeEdge("Canteen",         "Auditorium",      100));
            edgeRepo.save(makeEdge("Canteen",         "CS Department",   210));
            edgeRepo.save(makeEdge("Auditorium",      "Electrical Dept", 150));
            edgeRepo.save(makeEdge("CS Department",   "Mechanical Dept", 130));
            edgeRepo.save(makeEdge("CS Department",   "Electrical Dept", 140));
            edgeRepo.save(makeEdge("Mechanical Dept", "Hostel A",        110));
            edgeRepo.save(makeEdge("Electrical Dept", "Hostel B",        110));
            edgeRepo.save(makeEdge("Hostel A",        "Sports Ground",   150));
            edgeRepo.save(makeEdge("Hostel B",        "Sports Ground",   120));

            System.out.println("Default campus data seeded! 14 locations, 18 paths.");
        };
    }

    private Location makeLocation(String name, String type, double x, double y) {
        Location l = new Location();
        l.setName(name);
        l.setType(type);
        l.setX(x);
        l.setY(y);
        return l;
    }

    private PathEdge makeEdge(String from, String to, int distance) {
        PathEdge e = new PathEdge();
        e.setFromLocation(from);
        e.setToLocation(to);
        e.setDistance(distance);
        return e;
    }
}
