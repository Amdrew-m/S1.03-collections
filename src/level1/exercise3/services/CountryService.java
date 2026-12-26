package level1.exercise3.services;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashMap;
import java.util.Scanner;

public class CountryService {

    private HashMap<String, String> countries = new HashMap<>();

    public void loadCountries() throws FileNotFoundException {
        File file = new File("resources/countries.txt");
        Scanner scanner = new Scanner(file);

        while (scanner.hasNextLine()) {

            String line = scanner.nextLine();
            String[] parts = line.split(" ");
            if (!line.isEmpty()){

            countries.put(parts[0], parts[1]);
            }
        }
        scanner.close();
    }

    public HashMap<String, String> getCountries() {
        return new HashMap<>(countries);

    }


}
