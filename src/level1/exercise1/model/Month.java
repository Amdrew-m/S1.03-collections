package level1.exercise1.model;

import java.util.List;
import java.util.Objects;

public class Month {

    private final String name;


    public Month(String name) {
        this.name = name;

    }

    public String getName() {
        return name;

    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Month other)) return false;
        return name.equals(other.name);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(name);
    }


}
