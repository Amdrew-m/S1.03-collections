package level3;

import level3.model.Person;
import level3.services.PersonService;
import level3.ui.ConsoleUI;

import java.io.FileNotFoundException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws FileNotFoundException {


        PersonService personService = new PersonService();
        personService.loadPeople();

        Scanner scanner = new Scanner(System.in);
        ConsoleUI consoleUI = new ConsoleUI(personService, scanner);
        consoleUI.start();
    }
}
