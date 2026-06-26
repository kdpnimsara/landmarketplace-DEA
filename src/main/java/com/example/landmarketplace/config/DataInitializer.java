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







 */