package level1.exercise2.services;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

public class NumberService {

    private final List<Integer> numbers = new ArrayList<>();

    public void addNumbers() {
        Integer[] initialNumbers = {10, 20, 30, 40, 50};

        for (Integer number : initialNumbers) {
            numbers.add(number);
        }
    }

    public List<Integer> getReversedNumbers() {
        List<Integer> reversedNumbers = new ArrayList<>();
        ListIterator<Integer> it = numbers.listIterator(numbers.size());

        while (it.hasPrevious()) {
            Integer currentNumber = it.previous();
            reversedNumbers.add(currentNumber);
        }
        return reversedNumbers;
    }

    public List<Integer> getNumbers() {
        return new ArrayList<>(numbers);
    }


}
