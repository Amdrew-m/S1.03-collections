package level1.exercise1;

import level1.exercise1.model.Month;
import level1.exercise1.services.MonthService;

import java.util.HashSet;

public class MonthDemo {

    public static void testMonthOrder() {
        MonthService monthService = new MonthService();
        monthService.addInitialMonths();
        monthService.insertAugust();

        for (Month month : monthService.getMonths()) {
            System.out.println(month.getName());
        }
    }

    public static void testDuplicates() {
        MonthService monthService = new MonthService();
        monthService.addInitialMonths();
        monthService.insertAugust();
        monthService.insertAugust();
        System.out.println(monthService.getMonths().size());
        System.out.println(monthService.getUniqueMonths().size());
    }

}
