package com.carlos.musicplayer.services;

import com.carlos.musicplayer.models.Song;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.util.Duration;

import java.io.File;

public class PlayerService {
    private MediaPlayer mediaPlayer;
    private final BooleanProperty ready = new SimpleBooleanProperty(false);
    private final BooleanProperty playing = new SimpleBooleanProperty(false);
    private final BooleanProperty repeating = new SimpleBooleanProperty(false);
    private final BooleanProperty shuffle = new SimpleBooleanProperty(false);
    private final ObjectProperty<Duration> currentTime = new SimpleObjectProperty<>();

    public void play(Song song) {
        if (mediaPlayer != null) {
            mediaPlayer.stop();
        }

        Media media = new Media(new File(song.getPath()).toURI().toString());
        mediaPlayer = new MediaPlayer(media);
        ready.set(false);
        mediaPlayer.setOnReady(() -> {
            Duration duration = media.getDuration();
            song.setDuration(duration);
            ready.set(true);
        });

        mediaPlayer.currentTimeProperty().addListener((obs, oldVal, newVal) -> {
            currentTime.set(newVal);
        });

        mediaPlayer.play();
        playing.set(true);

        mediaPlayer.setOnEndOfMedia(this::setOnEnd);
    }

    public void pause() {
        if (mediaPlayer != null) {
            mediaPlayer.pause();
            playing.set(false);
        }
    }

    public void resume() {
        if (mediaPlayer != null) {
            mediaPlayer.play();
            playing.set(true);
        }
    }

    public void stop() {
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            playing.set(false);
        }
    }

    public void seek(Duration position) {
        if (mediaPlayer != null) {
            mediaPlayer.seek(position);
        }
    }

    public void setOnEnd() {
        if (repeating.get()) {
            mediaPlayer.seek(Duration.ZERO);
            mediaPlayer.play();
        } else {
            Service.getInstance().getPlaylistService().nextSong();
        }
    }

    public MediaPlayer getMediaPlayer() {
        return mediaPlayer;
    }

    public boolean isReady() {
        return ready.get();
    }

    public BooleanProperty readyProperty() {
        return ready;
    }

    public boolean isPlaying() {
        return playing.get();
    }

    public BooleanProperty playingProperty() {
        return playing;
    }

    public boolean isRepeating() {
        return repeating.get();
    }

    public BooleanProperty repeatingProperty() {
        return repeating;
    }

    public void changeRepeating() {
        repeating.set(!repeating.get());
    }

    public boolean isShuffle() {
        return shuffle.get();
    }

    public BooleanProperty shuffleProperty() {
        return shuffle;
    }

    public void changeShuffle() {
        shuffle.set(!shuffle.get());
    }

    public Duration getCurrentTime() {
        return currentTime.get();
    }

    public ObjectProperty<Duration> currentTimeProperty() {
        return currentTime;
    }
}
