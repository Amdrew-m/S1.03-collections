package level2.exercise1.model;


import java.util.Objects;

public class Restaurant {
    private final String name;
    private final int score;

    public Restaurant(String name, int score){
        this.name = name;
        this.score = score;
    }

    public String getName(){
        return name;
    }

    public  int getScore(){
        return score;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Restaurant other)) return false;
        return name.equals(other.name) && score == (other.score);
    }

    @Override
    public int hashCode( ) {
        return Objects.hash(name,score);
    }


}
