package level1.exercise3.services;

import java.io.FileWriter;
import java.io.IOException;

public class RankingService {

    public void saveScore(String name, int score) throws IOException {

        FileWriter writer = new FileWriter("resources/classificacio.txt", true);

        writer.write("Nombre: " + name + " Puntuacion: " + score + "\n");

        writer.close();

    }

}
