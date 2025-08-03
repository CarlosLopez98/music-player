package com.carlos.musicplayer.services;

import com.carlos.musicplayer.models.Playlist;
import com.carlos.musicplayer.models.Song;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.collections.ObservableList;

public class PlaylistService {
    private final Playlist playlist;
    private final ObjectProperty<Song> currentSong = new SimpleObjectProperty<>();

    public PlaylistService() {
        playlist = new Playlist();
    }

    public void addSong(Song song) {
        if (playlist.isEmpty()) {
            playlist.addSong(song);
            Service.getInstance().getPlayerService().play(playlist.getCurrentSong());
            currentSong.set(playlist.getCurrentSong());
        } else {
            playlist.addSong(song);
        }
    }

    public void playSong(Song song) {
        if (currentSong.get() != song) {
            playlist.changeSong(song);
            currentSong.set(playlist.getCurrentSong());
            Service.getInstance().getPlayerService().play(currentSong.get());
        }
    }

    public void playNext(Song song) {
        playlist.playNext(song);
    }

    public void nextSong() {
        if (!Service.getInstance().getPlayerService().isRepeating()) {
            if (playlist.hasNext()) {
                playlist.next();
                currentSong.set(playlist.getCurrentSong());
                Service.getInstance().getPlayerService().play(currentSong.get());
            }
        }
    }

    public void previousSong() {
        if (!Service.getInstance().getPlayerService().isRepeating()) {
            if (playlist.hasPrevious()) {
                playlist.previous();
                currentSong.set(playlist.getCurrentSong());
                Service.getInstance().getPlayerService().play(currentSong.get());
            }
        } else {
            Service.getInstance().getPlayerService().stop();
            Service.getInstance().getPlayerService().resume();
        }
    }

    public void removeSong(Song song) {
        playlist.removeSong(song);
    }

    public ObservableList<Song> getSongs() {
        return playlist.getSongs();
    }

    public void originalOrder() {
        playlist.goBackToOriginal();
    }

    public void shuffle() {
        playlist.shuffle();
    }

    public Song getCurrentSong() {
        return currentSong.get();
    }

    public int getCurrentIndex() {
        return playlist.getCurrentIndex();
    }

    public ObjectProperty<Song> currentSongProperty() {
        return currentSong;
    }
}
