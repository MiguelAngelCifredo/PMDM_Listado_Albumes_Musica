package dam.pmdm.listadoalbummusica.model;

import java.io.Serializable;
import java.util.List;

public class Album implements Serializable {

    private String title;
    private String releaseDate;
    private String copiesSold;
    private String imageResourceName;
    private List<Song> songs;

    public Album(String title, String releaseDate, String copiesSold, String imageResourceName, List<Song> songs) {
        this.title = title;
        this.releaseDate = releaseDate;
        this.copiesSold = copiesSold;
        this.imageResourceName = imageResourceName;
        this.songs = songs;
    }

    // Getters y Setters
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getReleaseDate() {
        return releaseDate;
    }

    public void setReleaseDate(String releaseDate) {
        this.releaseDate = releaseDate;
    }

    public String getCopiesSold() {
        return copiesSold;
    }

    public void setCopiesSold(String copiesSold) {
        this.copiesSold = copiesSold;
    }

    public String getImageResourceName() {
        return imageResourceName;
    }

    public void setImageResourceName(String imageResourceName) {
        this.imageResourceName = imageResourceName;
    }

    public List<Song> getSongs() {
        return songs;
    }

    public void setSongs(List<Song> songs) {
        this.songs = songs;
    }

}