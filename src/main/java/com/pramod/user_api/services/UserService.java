package com.pramod.user_api.services;

import com.pramod.user_api.entities.Addresses;
import com.pramod.user_api.entities.User;
import com.pramod.user_api.repositories.*;

import jakarta.persistence.EntityManager;
import lombok.AllArgsConstructor;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
@AllArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final EntityManager entityManager;
    private final ProfileRepository profileRepository;
    private final AddressRepository addressRepository;
    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    // Demonstrate entity states
    @Transactional
    public void showEntityStates() {

        var user = User.builder()
                .name("John doe")
                .email("john.doe@example.com")
                .password("password123")
                .build();

        if (entityManager.contains(user)) {
            System.out.println("Persistent");
        } else {
            System.out.println("Transient");
        }

        userRepository.save(user);

        System.out.println(
                entityManager.contains(user)
                        ? "Persistent after save"
                        : "Not persistent"
        );
    }

    // Demonstrate related entity fetching
    @Transactional
    public void showRelatedEntities() {

        var profile = profileRepository.findById(2L)
                .orElseThrow();

        System.out.println(profile.getUser().getEmail());
    }

    // Fetch address
    @Transactional(readOnly = true)
    public void fetchAddress() {

        var address = addressRepository.findById(1L)
                .orElseThrow();

        System.out.println(address);
    }

    // Persist related entities
    @Transactional
    public void persistRelated() {

        var user = User.builder()
                .name("Pramod Gunjal")
                .email("prammod.g@example.com")
                .password("password123")
                .build();

        var address = Addresses.builder()
                .street("123 Main St")
                .city("Anytown")
                .state("CA")
                .zip("12345")
                .build();

        user.addAddress(address);

        userRepository.save(user);
    }


}
