package level3.ui;

import level3.model.Person;
import level3.services.PersonService;
import java.util.List;
import java.util.Scanner;

public class ConsoleUI {
    private final PersonService personService;
    private final Scanner scanner;


    public ConsoleUI(PersonService personService, Scanner scanner) {
        this.personService = personService;
        this.scanner = scanner;
    }

    public void start() {
        String option;
        do {
            showMenu();
            option = scanner.nextLine();
            handleOption(option);
        } while (!option.equals("0"));

    }

    private void showMenu() {
        System.out.println("""
                1. Introducir persona
                2. Mostrar personas por nombre (A-Z)
                3. Mostrar personas por nombre (Z-A)
                4. Mostrar personas por apellidos (A-Z)
                5. Mostrar personas por apellidos (Z-A)
                6. Mostrar personas por DNI (1-9)
                7. Mostrar personas por DNI (9-1)
                0. Salir
                """);
    }

    private void handleOption(String option) {
        switch (option) {
            case "1" -> addNewPerson();
            case "2" -> showPeople(personService.getSortedByName());
            case "3" -> showPeople(personService.getSortedByNameDesc());
            case "4" -> showPeople(personService.getSortedByLastName());
            case "5" -> showPeople(personService.getSortedByLastNameDesc());
            case "6" -> showPeople(personService.getSortedByDni());
            case "7" -> showPeople(personService.getSortedByDniDesc());
            case "0" -> System.out.println("Hasta luego");
            default -> System.out.println("Opcion no valida");
        }
    }

    private void addNewPerson() {
        System.out.println("Nombre: ");
        String name = scanner.nextLine();

        System.out.println("Apellido: ");
        String lastName = scanner.nextLine();

        System.out.println("Dni: ");
        String dni = scanner.nextLine();

        Person person = new Person(name, lastName, dni);
        personService.addPerson(person);

        System.out.println("Persona añadida: " + name + " " + lastName);
    }

    private void showPeople(List<Person> personList) {
        String format = "%-12s%-22s%s%n";
        System.out.printf(format, "Nombre", "Apellidos", "DNI");
        for (Person person : personList) {
            System.out.printf(format, person.getName(), person.getLastName(), person.getDni());
        }
    }


}
