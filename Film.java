public class Film {
    private String judul;
    private String genre;
    private String tahunRilis;
    private String pathGambar;

    public Film(String judul, String genre, String tahunRilis, String pathGambar) {
        this.judul = judul;
        this.genre = genre;
        this.tahunRilis = tahunRilis;
        this.pathGambar = pathGambar;
    }

    public String getJudul() {
        return judul;
    }

    public String getGenre() {
        return genre;
    }

    public String getTahunRilis() {
        return tahunRilis;
    }

    public String getPathGambar() {
        return pathGambar;
    }

    @Override
    public String toString() {
        return judul;
    }
}
