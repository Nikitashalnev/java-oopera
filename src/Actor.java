import java.util.Objects;

public class Actor extends Person {
    private int height;

    public Actor(
            String name,
            String surname,
            Gender gender,
            int height
    ) {
        super(name, surname, gender);
        this.height = height;
    }

    public int getHeight() {
        return height;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Actor)) {
            return false;
        }

        Actor actor = (Actor) obj;

        return height == actor.height
                && name.equals(actor.name)
                && surname.equals(actor.surname);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, surname, height);
    }

    @Override
    public String toString() {
        return "Актёр: " + super.toString() + ", рост: " + height;
    }
}