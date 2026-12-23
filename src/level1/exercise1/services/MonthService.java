package level1.exercise1.services;

import level1.exercise1.model.Month;

import java.util.ArrayList;
import java.util.List;

public class MonthService {

    private final List<Month> months = new ArrayList<>();


    public void addInitialMonths() {
        String[] monthNames = {"January", "February", "March", "April", "May", "June", "July", "September", "October", "November", "December"};

        for (String month : monthNames) {
            months.add(new Month(month));
        }

    }

    public void insertAugust() {
        months.add(7, new Month("August"));
    }

    public List<Month> getMonths() {
        return new ArrayList<>(months);
    }

}
