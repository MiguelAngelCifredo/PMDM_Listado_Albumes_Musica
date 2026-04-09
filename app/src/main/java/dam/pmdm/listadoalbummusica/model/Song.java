package dam.pmdm.listadoalbummusica.model;

import java.io.Serializable;

public class Song implements Serializable {
    private String title;
    private String youtubeUrl;
    private String lyrics;

    public Song(String title, String youtubeUrl, String lyrics) {
        this.title = title;
        this.youtubeUrl = youtubeUrl;
        this.lyrics = lyrics;
    }

    // Getters y Setters
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getYoutubeUrl() {
        return youtubeUrl;
    }

    public void setYoutubeUrl(String youtubeUrl) {
        this.youtubeUrl = youtubeUrl;
    }

    public String getLyrics() {
        return lyrics;
    }

    public void setLyrics(String lyrics) {
        this.lyrics = lyrics;
    }
}