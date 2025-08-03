package com.carlos.musicplayer.models;

import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.scene.image.Image;
import javafx.util.Duration;

public class Song {
    private final StringProperty title = new SimpleStringProperty();
    private final StringProperty artist = new SimpleStringProperty();
    private Duration duration;
    private String path;
    private final ObjectProperty<Image> cover = new SimpleObjectProperty<>();

    public Song(String title, String artist, String path) {
        this.title.set(title);
        this.artist.set(artist);
        this.path = path;
        this.cover.set(null);
    }

    public Song(String title, String artist, String path, Image cover) {
        this.title.set(title);
        this.artist.set(artist);
        this.path = path;
        this.cover.set(cover);
    }

    public String getTitle() {
        return title.get();
    }

    public void setTitle(String title) {
        this.title.set(title);
    }

    public StringProperty titleProperty() {
        return title;
    }

    public String getArtist() {
        return artist.get();
    }

    public void setArtist(String artist) {
        this.artist.set(artist);
    }

    public StringProperty artistProperty() {
        return artist;
    }

    public Duration getDuration() {
        return duration;
    }

    public void setDuration(Duration duration) {
        this.duration = duration;
    }

    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }

    public Image getCover() {
        return cover.get();
    }

    public void setCover(Image cover) {
        this.cover.set(cover);
    }

    public ObjectProperty<Image> coverProperty() {
        return cover;
    }

    @Override
    public String toString() {
        return "Song{" +
                "title='" + title + '\'' +
                '}';
    }
}
