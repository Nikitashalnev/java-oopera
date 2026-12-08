import java.util.ArrayList;

public class Show {
    private String title;
    private int duration;
    private Director director;
    private ArrayList<Actor> listOfActors;

    public Show(
            String title,
            int duration,
            Director director,
            ArrayList<Actor> listOfActors
    ) {
        this.title = title;
        this.duration = duration;
        this.director = director;
        this.listOfActors = listOfActors;
    }

    public void addActor(Actor actor) {
        if (!listOfActors.contains(actor)) {
            listOfActors.add(actor);
        } else {
            System.out.println("Этот актер уже есть");
        }
    }

    public void printDirector() {
        System.out.println(
                "Режиссёр: " + director.getName()
                        + " " + director.getSurname()
        );
    }

    public void printActors() {
        for (Actor actor : listOfActors) {
            System.out.println(actor);
        }
    }

    public void replaceActor(Actor newActor, String oldSurname) {
        for (int i = 0; i < listOfActors.size(); i++) {
            Actor actor = listOfActors.get(i);

            if (actor.getSurname().equals(oldSurname)) {
                listOfActors.set(i, newActor);
                return;
            }
        }

        System.out.println(
                "Актёр с фамилией " + oldSurname + " не найден."
        );
    }
}
