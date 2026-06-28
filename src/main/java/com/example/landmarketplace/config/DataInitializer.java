package com.example.landmarketplace.config;

import com.example.landmarketplace.entity.Land;
import com.example.landmarketplace.entity.User;
import com.example.landmarketplace.repository.LandRepo;
import com.example.landmarketplace.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;
import java.util.Random;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initDatabase(LandRepo landRepo, UserRepository userRepository, PasswordEncoder passwordEncoder) {
        return args -> {

            if (userRepository.count() == 0) {
                User seller = new User();
                seller.setUsername("seller");
                seller.setPassword(passwordEncoder.encode("seller123"));
                seller.setRole("ROLE_SELLER");
                userRepository.save(seller);
                System.out.println("Demo seller created — username: seller, password: seller123");
            }

            if (userRepository.findByUsername("admin").isEmpty()) {
                User admin = new User();
                admin.setUsername("admin");
                admin.setPassword(passwordEncoder.encode("admin123"));
                admin.setRole("ROLE_ADMIN");
                userRepository.save(admin);
                System.out.println(" Admin created — username: admin, password: admin123");
            }


            if (landRepo.count() == 0) {

                String[] locations = {"Colombo", "Gampaha", "Kandy", "Kurunegala", "Negombo", "Galle", "Matara", "Kalutara"};
                String[] types = {"Residential", "Commercial", "Agriculture", "Bare Land"};
                String[] prefixes = {"077", "071", "070", "076", "075", "072", "078"};
                String[] imageUrls = {
                        "https://images.unsplash.com/photo-1500382017468-9049fed747ef?w=600",
                        "https://images.unsplash.com/photo-1600585154340-be6161a56a0c?w=600",
                        "https://images.unsplash.com/photo-1600596542815-ffad4c1539a9?w=600",
                        "https://images.unsplash.com/photo-1600047509800-ba93f0a70449?w=600",
                        "https://images.unsplash.com/photo-1564013838968-5e3a4c5d8c5c?w=600",
                        "https://images.unsplash.com/photo-1582268611958-ebfd161ef9f9?w=600",
                        "https://images.unsplash.com/photo-1512917774080-9991f1c4c750?w=600",
                        "https://images.unsplash.com/photo-1605276374102-de4c2a2cf631?w=600",
                        "https://images.unsplash.com/photo-1570129477492-45c003edd2be?w=600",
                        "https://images.unsplash.com/photo-1600585154526-990d7a6b9a0e?w=600",
                        "https://images.unsplash.com/photo-1513584684374-85966a5f408f?w=600",
                        "https://images.unsplash.com/photo-1600566752355-35792bedcfea?w=600",
                        "https://images.unsplash.com/photo-1600607687939-ce8a6c25118c?w=600",
                        "https://images.unsplash.com/photo-1600607687644-c7171b42498b?w=600",
                        "https://images.unsplash.com/photo-1560518883-ce09059eeffa?w=600",
                        "https://images.unsplash.com/photo-1449844913928-90a092291edf?w=600",
                        "https://images.unsplash.com/photo-1505843513577-22bb7d438454?w=600",
                        "https://images.unsplash.com/photo-1460317445759-56833512a7b0?w=600",
                        "https://images.unsplash.com/photo-1523216785755-165c6b7e96c3?w=600",
                        "https://images.unsplash.com/photo-1558618666-fcd25c85cd64?w=600",
                        "https://images.unsplash.com/photo-1599807994472-2827a1531489?w=600",
                        "https://images.unsplash.com/photo-1600047509358-6375e6388434?w=600",
                        "https://images.unsplash.com/photo-1600566753190-17f0bc2a6b82?w=600",
                        "https://images.unsplash.com/photo-1613490494856-16587a2da4a2?w=600",
                        "https://images.unsplash.com/photo-1613979613654-14ede4d1a046?w=600",
                        "https://images.unsplash.com/photo-1613979617041-82b8e90a5df2?w=600",
                        "https://images.unsplash.com/photo-1628743713799-7939fd61d0aa?w=600",
                        "https://images.unsplash.com/photo-1631889444881-d783bb434ed7?w=600",
                        "https://images.unsplash.com/photo-1568605114967-a0c91787886a?w=600",
                        "https://images.unsplash.com/photo-1572120360610-d971b9fd776b?w=600",
                        "https://images.unsplash.com/photo-1564013838968-5ae3869a1f6d?w=600",
                        "https://images.unsplash.com/photo-1583606432824-4b389310a679?w=600",
                        "https://images.unsplash.com/photo-1582407947304-f0a299fe3953?w=600",
                        "https://images.unsplash.com/photo-1502672260266-1c1ef2d93688?w=600",
                        "https://images.unsplash.com/photo-1582719478250-c89cae4dc85b?w=600",
                        "https://images.unsplash.com/photo-1558036932-0ed3a7b77c5?w=600",
                        "https://images.unsplash.com/photo-1599696845710-8b23b10544fa?w=600",
                        "https://images.unsplash.com/photo-1518780668777-3ceca4a69503?w=600",
                        "https://images.unsplash.com/photo-1560448204-60389da445a9?w=600",
                        "https://images.unsplash.com/photo-1560448075-cbc630bb9323?w=600",
                        "https://images.unsplash.com/photo-1576947478169-3534b0778ea8?w=600",
                        "https://images.unsplash.com/photo-1503387762-592deb58ef4e?w=600",
                        "https://images.unsplash.com/photo-1480070718552-6c0f8d0b0f5a?w=600",
                        "https://images.unsplash.com/photo-1439867769840-56d257a702de?w=600",
                        "https://images.unsplash.com/photo-1605146769289-440113cc3d00?w=600",
                        "https://images.unsplash.com/photo-1600585152915-d208bec867a1?w=600",
                        "https://images.unsplash.com/photo-1600607687920-4e2a09cf159d?w=600",
                        "https://images.unsplash.com/photo-1600210492486-724fe5c68fb0?w=600",
                        "https://images.unsplash.com/photo-1600573472552-8b3559d3112a?w=600",
                        "https://images.unsplash.com/photo-1600607688969-a5bfcd646154?w=600"
                };

                Random random = new Random();
                System.out.println(" Generating 50 HIGHLY ADVANCED mock lands into the database...");

                for (int i = 1; i <= 50; i++) {
                    Land land = new Land();

                    String loc = locations[random.nextInt(locations.length)];
                    String type = types[random.nextInt(types.length)];

                    double size = 10 + random.nextInt(40); // perches 10 - 50
                    double perchPrice = 200000 + (random.nextInt(8) * 100000); // LKR 200000 - 100000
                    double totalPrice = size * perchPrice;

                    land.setTitle("Premium " + (int)size + " Perch " + type + " Land in " + loc);
                    land.setLocation(loc);
                    land.setPrice(totalPrice);
                    land.setPerchPrice(perchPrice);
                    land.setLandType(type);
                    land.setSize(size);

                    land.setDescription("Highly valuable " + type.toLowerCase() + " property located in " + loc +
                            ". Clear deeds, " + (5 + random.nextInt(15)) + " mins to the main town. Perfect investment opportunity.");

                    land.setContactNumber(prefixes[i % prefixes.length] + String.format("%07d", 1234567 + i));
                    land.setImageUrl(imageUrls[(i - 1) % imageUrls.length]);
                    land.setStatus(random.nextDouble() > 0.15 ? "AVAILABLE" : "SOLD");

                    landRepo.save(land);
                }

                System.out.println(" SUCCESS: 50 Advanced Lands inserted automatically!");
            } else {
                System.out.println(" Database already has data. Skipping auto-initialization.");
            }
        };
    }
}