import java.util.ArrayList;

public class Theatre {
    public static void main(String[] args) {
        Actor actor1 = new Actor(
                "Иван", "Петров", Gender.MALE, 180
        );
        Actor actor2 = new Actor(
                "Анна", "Смирнова", Gender.FEMALE, 170
        );
        Actor actor3 = new Actor(
                "Ольга", "Иванова", Gender.FEMALE, 165
        );

        Director director1 = new Director(
                "Алексей", "Соколов", Gender.MALE, 10
        );
        Director director2 = new Director(
                "Мария", "Павлова", Gender.FEMALE, 15
        );

        String musicAuthor = "Пётр Чайковский";
        String choreographer = "Михаил Фокин";

        Show show = new Show(
                "Гроза",
                120,
                director1,
                new ArrayList<>()
        );

        Opera opera = new Opera(
                "Травиата",
                150,
                director2,
                new ArrayList<>(),
                musicAuthor,
                "История любви Виолетты и Альфреда.",
                40
        );

        Ballet ballet = new Ballet(
                "Лебединое озеро",
                130,
                director1,
                new ArrayList<>(),
                musicAuthor,
                "Принц Зигфрид встречает заколдованную Одетту.",
                choreographer
        );

        show.addActor(actor1);
        show.addActor(actor2);

        opera.addActor(actor2);
        opera.addActor(actor3);

        ballet.addActor(actor1);
        ballet.addActor(actor3);

        show.printActors();
        opera.printActors();
        ballet.printActors();

        show.replaceActor(actor3, actor1.getSurname());
        show.printActors();

        opera.replaceActor(actor1, "Несуществующий");

        opera.printLibretto();
        ballet.printLibretto();
    }
}