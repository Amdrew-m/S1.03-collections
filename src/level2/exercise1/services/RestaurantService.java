package level2.exercise1.services;

import level2.exercise1.model.Restaurant;

import java.util.HashSet;
import java.util.Set;

public class RestaurantService {
    private final Set<Restaurant> restaurants = new HashSet<>();

    public boolean addRestaurants(Restaurant restaurant){
        return restaurants.add(restaurant);
    }
}
