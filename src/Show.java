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

    public void addActor(Actor newActor) {
        for (Actor actor : listOfActors) {
            if (actor.getName().equals(newActor.getName())
                    && actor.getSurname().equals(newActor.getSurname())
                    && actor.getHeight() == newActor.getHeight()) {
                System.out.println("Этот актёр уже участвует в спектакле.");
                return;
            }
        }

        listOfActors.add(newActor);
    }

    public void printActors() {
        System.out.println("Актёры спектакля «" + title + "»:");

        for (Actor actor : listOfActors) {
            System.out.println(
                    actor.getName() + " "
                            + actor.getSurname()
                            + " (" + actor.getHeight() + " см)"
            );
        }
    }

    public void printDirector() {
        System.out.println(
                "Режиссёр: " + director.getName() + " " + director.getSurname()
        );
    }

    public void replaceActor(Actor newActor, String oldSurname) {
        for (int i = 0; i < listOfActors.size(); i++) {
            if (listOfActors.get(i).getSurname().equals(oldSurname)) {
                listOfActors.set(i, newActor);
                return;
            }
        }

        System.out.println(
                "Актёр с фамилией " + oldSurname + " не найден."
        );
    }
}
