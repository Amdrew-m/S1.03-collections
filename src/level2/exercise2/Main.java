package level2.exercise2;

import level2.exercise1.model.Restaurant;
import level2.exercise2.services.RestaurantService;

public class Main {
    public static void main(String[] args) {

        RestaurantService service = new RestaurantService();
        Restaurant restaurant1 = new Restaurant("Restaurant B",8);
        Restaurant restaurant2 = new Restaurant("Restaurant A",7);
        Restaurant restaurant3 = new Restaurant("Restaurant A",9);

        service.addRestaurant(restaurant1);
        service.addRestaurant(restaurant2);
        service.addRestaurant(restaurant3);
        for (Restaurant restaurant : service.getSortedRestaurants()){
            System.out.println(restaurant.getName() + ", " + "Puntuacion: "+ restaurant.getScore() );
        }




    }



}
