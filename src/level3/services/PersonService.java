package level3.services;

import level3.model.Person;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class PersonService {

    private final List<Person> personList = new ArrayList<>();

    public void addPerson(Person person) {
        personList.add(person);
    }

    public boolean existsByDni(String dni){
        for ( Person person : personList){
            if (person.getDni().equals(dni)) return  true;
        }
        return  false;
    }

    public void loadPeople() throws FileNotFoundException {
        File file = new File("resources/people.csv");
        Scanner scanner = new Scanner(file);

        while (scanner.hasNextLine()) {
            String line = scanner.nextLine();
            if (!line.isEmpty()) {
                String[] data = line.split(",");

                Person person = new Person(data[0], data[1], data[2]);
                personList.add(person);
            }
        }
        scanner.close();
    }

    public List<Person> getPersonList() {
        return personList;
    }


    public List<Person> getSortedByName(){
        Comparator<Person> order = Comparator.comparing(Person::getName);
       return  sortBy(order);
    }

    public List<Person> getSortedByNameDesc(){
        Comparator<Person> order = Comparator.comparing(Person::getName).reversed();
        return sortBy(order);
    }


    public List<Person>getSortedByLastName(){
        Comparator<Person> order = Comparator.comparing(Person::getLastName);
        return sortBy(order);
    }

    public List<Person>getSortedByLastNameDesc(){
        Comparator<Person> order = Comparator.comparing(Person::getLastName).reversed();
        return sortBy(order);
    }



    public List<Person>getSortedByDni(){
        Comparator<Person>order = Comparator.comparing(Person::getDni);
        return sortBy(order);
    }

    public List<Person>getSortedByDniDesc(){
        Comparator<Person>order = Comparator.comparing(Person::getDni).reversed();
        return sortBy(order);
    }

    private List<Person> sortBy(Comparator<Person> order){
        personList.sort(order);
        return  personList;
    }

}
