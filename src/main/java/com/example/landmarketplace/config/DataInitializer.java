import com.example.landmarketplace.repository.LandRepo;
import com.example.landmarketplace.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;
/*
@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initDatabase(LandRepo landRepo,
                                   UserRepository userRepository,
                                   PasswordEncoder passwordEncoder) {

        return args -> {

        };
    }
}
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
                System.out.println("✅ Admin created — username: admin, password: admin123");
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
                    "https://images.unsplash.com/photo-1600607687939-ce8a6c25118c?w=600",  mekat commit ekak denna










 */