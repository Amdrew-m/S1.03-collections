package level2.exercise1;

import level2.exercise1.model.Restaurant;
import level2.exercise1.services.RestaurantService;

public class Main {
    public static void main(String[] args) {

        RestaurantService service = new RestaurantService();
        System.out.println(service.addRestaurant(new Restaurant("Restaurant A", 9)));
        System.out.println(service.addRestaurant(new Restaurant("Restaurant A", 7)));
        System.out.println(service.addRestaurant(new Restaurant("Restaurant A", 9)));


    }




}
