package level1.exercise3.ui;

import level1.exercise3.services.GameService;
import level1.exercise3.services.RankingService;

import javax.print.DocFlavor;
import java.io.IOException;
import java.util.List;
import java.util.Scanner;

public class ConsoleUI {

    private GameService gameService;
    private RankingService rankingService;
    private Scanner scanner;


    public ConsoleUI(GameService gameService, RankingService rankingService) {
        this.gameService = gameService;
        this.rankingService = rankingService;
        this.scanner = new Scanner(System.in);
    }

    public  void start(){
       String name = askName();
       playRounds();
        System.out.println(name + ", tu puntuacion es " + gameService.getScore());

        try {
           rankingService.saveScore(name, gameService.getScore());
        }catch (IOException e){
            System.out.println("No se ha podido guardar la puntuacion");
        }
    }

    private String askName() {
        System.out.println("Como te llamas? ");
        return scanner.nextLine();
    }

    private void playRounds() {
        List<String> selectedCountries = gameService.selectRandomCountries();

        for (String country : selectedCountries) {
            System.out.println("¿Cual es la capital de " + country.replace("_", " ") + "?");

            String answer = scanner.nextLine();
            if (gameService.checkAnswer(country, answer)) {
                System.out.println("¡Correcto!");
            }else {
                System.out.println("Incorrecto");
            }
        }

    }

}
