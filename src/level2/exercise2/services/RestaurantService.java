package level2.exercise2.services;

import level2.exercise1.model.Restaurant;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class RestaurantService {

    private final List<Restaurant> restaurants = new ArrayList<>();

    public void addRestaurant(Restaurant restaurant) {
        restaurants.add(restaurant);
    }

    public List<Restaurant> getSortedRestaurants() {
        Comparator<Restaurant> order = Comparator.comparing(Restaurant::getName)
                .thenComparing(Comparator.comparing(Restaurant::getScore).reversed());
        restaurants.sort(order);
        return restaurants;
    }
}
