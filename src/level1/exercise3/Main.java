package level1.exercise3;

import level1.exercise3.services.CountryService;
import level1.exercise3.services.GameService;
import level1.exercise3.services.RankingService;
import level1.exercise3.ui.ConsoleUI;

import java.io.FileNotFoundException;


public class Main {
    public static void main(String[] args) {
        try {

            CountryService countryService = new CountryService();
            countryService.loadCountries();

            GameService gameService = new GameService(countryService.getCountries());

            RankingService rankingService = new RankingService();
            ConsoleUI consoleUI = new ConsoleUI(gameService, rankingService);
            consoleUI.start();


        } catch (FileNotFoundException e) {
            System.out.println("No se ha encontrado el fichero de paises");
        }


    }

}
