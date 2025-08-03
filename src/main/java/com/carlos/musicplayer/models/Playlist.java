package com.carlos.musicplayer.models;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.util.ArrayList;
import java.util.List;

public class Playlist {
    private final ObservableList<Song> songs;
    private final List<Song> originalOrder = new ArrayList<>();
    private int currentIndex;

    public Playlist() {
        songs = FXCollections.observableArrayList();
        currentIndex = 0;
    }

    public boolean isEmpty() {
        return songs.isEmpty();
    }

    public void addSong(Song song) {
        songs.add(song);
        originalOrder.add(song);
    }

    public void playNext(Song song) {
        removeSong(song);
        if (currentIndex < songs.size() - 1) {
            songs.add(currentIndex + 1, song);
        } else {
            songs.add(song);
        }
    }

    public void changeSong(Song song) {
        if (songs.contains(song)) {
            currentIndex = songs.indexOf(song);
        }
    }

    public void removeSong(Song song) {
        songs.remove(song);
        originalOrder.remove(song);
    }

    public void goBackToOriginal() {
        if (!songs.isEmpty()) {
            Song currentSong = songs.get(currentIndex);
            songs.setAll(originalOrder);
            currentIndex = songs.indexOf(currentSong);
        }
    }

    public void shuffle() {
        if (!songs.isEmpty()) {
            Song currentSong = songs.get(currentIndex);
            FXCollections.shuffle(songs);
            currentIndex = songs.indexOf(currentSong);
        }
    }

    public Song getCurrentSong() {
        if (currentIndex >= 0 && currentIndex < songs.size()) {
            return songs.get(currentIndex);
        }
        return null;
    }

    public void next() {
        currentIndex++;
    }

    public void previous() {
        currentIndex--;
    }

    public boolean hasNext() {
        return currentIndex < songs.size() - 1;
    }

    public boolean hasPrevious() {
        return currentIndex > 0;
    }

    public int getCurrentIndex() {
        return currentIndex;
    }

    public void setCurrentIndex(int currentIndex) {
        this.currentIndex = currentIndex;
    }

    public ObservableList<Song> getSongs() {
        return songs;
    }
}
