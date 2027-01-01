
package com.example.RestaurantService.config;

import com.example.RestaurantService.entity.Restaurant;
import com.example.RestaurantService.repository.RestaurantRepository;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class RestaurantDataInitializer implements CommandLineRunner {

    private final RestaurantRepository restaurantRepository;

    public RestaurantDataInitializer(RestaurantRepository restaurantRepository) {
        this.restaurantRepository = restaurantRepository;
    }

    @Override
    @Transactional
    public void run(String... args) {

        if (restaurantRepository.count() == 0) {

            Restaurant r1 = new Restaurant();
            r1.setName("Pizza Palace");
            r1.setDescription("Delicious Italian pizzas");
            r1.setAddress("Chennai");
            r1.setCuisine("Italian");
            r1.setImageUrl("https://example.com/pizza.jpg");
            r1.setRating(4.5);
            r1.setActive(true);

            Restaurant r2 = new Restaurant();
            r2.setName("Burger House");
            r2.setDescription("Fresh and tasty burgers");
            r2.setAddress("Bangalore");
            r2.setCuisine("American");
            r2.setImageUrl("https://example.com/burger.jpg");
            r2.setRating(4.3);
            r2.setActive(true);

            Restaurant r3 = new Restaurant();
            r3.setName("Spicy Kitchen");
            r3.setDescription("Authentic spicy Indian food");
            r3.setAddress("Hyderabad");
            r3.setCuisine("Indian");
            r3.setImageUrl("https://example.com/food.jpg");
            r3.setRating(4.6);
            r3.setActive(true);

            restaurantRepository.save(r1);
            restaurantRepository.save(r2);
            restaurantRepository.save(r3);

            System.out.println("Default restaurants inserted successfully.");
        }
    }
}
