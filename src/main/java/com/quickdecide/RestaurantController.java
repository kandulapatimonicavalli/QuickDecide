package com.quickdecide;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Random;

@RestController
@RequestMapping("/api/restaurants")
public class RestaurantController{
    private final RestaurantRepository restaurantRepository;
    private final Random random = new Random();

    // spring automatically passes in the repository ()

    public RestaurantController (RestaurantRepository restaurantRepository ){
        this.restaurantRepository = restaurantRepository;
    } 

    //POST/ api/restaurant

    @PostMapping
    public ResponseEntity<Restaurant> createRestaurant(@RequestBody Restaurant restaurant){
        Restaurant saved = restaurantRepository.save(restaurant);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    //GET/api/restaurants
    //GET/api/restaurants via cuisine type
    @GetMapping
    public List<Restaurant> getAllRestaurants(@RequestParam(required=false) String cuisineType){
        if (cuisineType != null && !cuisineType.isBlank()){
            return restaurantRepository.findByCuisineType(cuisineType);
        }
        return restaurantRepository.findAll();

    }

    //GET/api/restaurants/spin
    @GetMapping("/spin")
    public ResponseEntity<?>spin(@RequestParam(required=false) String cuisineType){
        List<Restaurant>restaurants;

        if (cuisineType !=null && !cuisineType.isBlank()){
            restaurants = restaurantRepository.findByCuisineType(cuisineType);
        }else{
            restaurants = restaurantRepository.findAll();
        }

        if (restaurants.isEmpty()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No restaurants found to spin");
        }

        int randomIndex = random.nextInt(restaurants.size());
        Restaurant picked = restaurants.get(randomIndex);

        return ResponseEntity.ok(picked);
    }
}


