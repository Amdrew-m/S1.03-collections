package level1.exercise3.services;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

public class GameService {
    private HashMap<String, String> countries;
    private int score;

    public GameService(HashMap<String, String> countries) {
        this.countries = countries;
    }

    public List<String> selectRandomCountries() {
        List<String> countryNames = new ArrayList<>(countries.keySet());
        Collections.shuffle(countryNames);

        List<String> selectedCountries = new ArrayList<>();
        for (int i = 0; i < 10; i++) {
            selectedCountries.add(countryNames.get(i));
        }
        return selectedCountries;
    }

    public boolean checkAnswer(String country, String answer) {

        String correctCapital = countries.get(country);
        correctCapital = correctCapital.replace("_"," ");

        if (correctCapital.equalsIgnoreCase(answer)) {

            score += 1;
            return true;

        }
        return false;

    }

    public  int getScore(){
       return score;
    }


}
