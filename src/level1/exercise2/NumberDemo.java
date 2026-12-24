package level1.exercise2;

import level1.exercise2.services.NumberService;

import java.util.ArrayList;

public class NumberDemo {

    public static void testReversedOrder() {

        NumberService numberService = new NumberService();
        numberService.addNumbers();
        System.out.println(numberService.getNumbers());
        System.out.println(numberService.getReversedNumbers());


    }

}
