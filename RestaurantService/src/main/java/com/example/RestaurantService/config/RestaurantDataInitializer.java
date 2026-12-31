package com.example.RestaurantService.config;

import com.example.RestaurantService.entity.Restaurant;
import com.example.RestaurantService.repository.RestaurantRepository;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class RestaurantDataInitializer implements CommandLineRunner {

    private final RestaurantRepository restaurantRepository;

    public RestaurantDataInitializer(
            RestaurantRepository restaurantRepository) {
        this.restaurantRepository = restaurantRepository;
    }

    @Override
    @Transactional
    public void run(String... args) {

        if (restaurantRepository.count() == 0) {

            Restaurant r1 = new Restaurant();
            r1.setName("Pizza Palace");
            r1.setDescription("Best pizza and fast food");
            r1.setAddress("Coimbatore");
            r1.setCuisine("Italian");
            r1.setImageUrl(
                    "https://images.unsplash.com/photo-1513104890138-7c749659a591"
            );
            r1.setRating(4.5);
            r1.setActive(true);

            Restaurant r2 = new Restaurant();
            r2.setName("Burger House");
            r2.setDescription("Delicious burgers and sandwiches");
            r2.setAddress("Chennai");
            r2.setCuisine("American");
            r2.setImageUrl(
                    "https://images.unsplash.com/photo-1568901346375-23c9450c58cd"
            );
            r2.setRating(4.3);
            r2.setActive(true);

            Restaurant r3 = new Restaurant();
            r3.setName("Spicy Kitchen");
            r3.setDescription("Indian meals and biryani");
            r3.setAddress("Bangalore");
            r3.setCuisine("Indian");
            r3.setImageUrl(
                    "https://images.unsplash.com/photo-1565557623262-b51c2513a641"
            );
            r3.setRating(4.6);
            r3.setActive(true);

            restaurantRepository.save(r1);
            restaurantRepository.save(r2);
            restaurantRepository.save(r3);

            System.out.println(
                    "Sample restaurants inserted successfully!"
            );
        } else {
            System.out.println(
                    "Restaurants already exist. Skipping initialization."
            );
        }
    }
}
