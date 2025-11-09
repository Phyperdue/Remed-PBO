public class FilmManager {
    public static Film[] getDaftarFilm() {
        return new Film[] {
            new Film("Inception", "Sci-Fi", "2010", "images/inception.jpg"),
            new Film("Interstellar", "Adventure, Drama", "2014", "images/interstellar.jpg"),
            new Film("Oppenheimer", "Biography, Drama", "2023", "images/oppenheimer.jpg"),
            new Film("The Dark Knight", "Action, Crime", "2008", "images/dark_knight.jpg"),
            new Film("Tenet", "Action, Sci-Fi", "2020", "images/tenet.jpg")
        };
    }
}
