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
        String name = askText("Nombre: ");
        String lastName = askText("Apellidos: ");
        String dni = askDni();

        if (personService.existsByDni(dni)) {
            System.out.println("Ya existe una persona con ese DNI");
        } else {
            Person person = new Person(name, lastName, dni);
            personService.addPerson(person);
            System.out.println("Persona añadida: " + name + " " + lastName);
        }
    }

    private String askText(String message) {
        String text;
        do {
            System.out.println(message);
            text = scanner.nextLine();
            if (text.isBlank()) {
                System.out.println("Este dato es obligatorio");
            }
        } while (text.isBlank());
        return text;

    }

    private boolean isValidDni(String dni) {
        String pattern = "\\d{8}[A-Z]";
        return dni.matches(pattern);
    }

    private String askDni() {
        String dni;
        do {
            dni = askText("DNI: ");
            if (!isValidDni(dni)) {
                System.out.println("Formato incorrecto");
            }
        } while (!isValidDni(dni));
        return dni;

    }

    private void showPeople(List<Person> personList) {
        String format = "%-12s%-22s%s%n";
        System.out.printf(format, "Nombre", "Apellidos", "DNI");
        for (Person person : personList) {
            System.out.printf(format, person.getName(), person.getLastName(), person.getDni());
        }
    }


}
