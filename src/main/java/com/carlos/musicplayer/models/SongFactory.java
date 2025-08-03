package com.carlos.musicplayer.models;

import javafx.collections.MapChangeListener;
import javafx.scene.image.Image;
import javafx.scene.media.Media;

import java.io.File;

public class SongFactory {
    public Song createFromFile(File file) {
        Media media = new Media(file.toURI().toString());
        Song song = new Song(file.getName().replace(".mp3", "").replace(".wav", "").replace(".aac", ""),
                "Unknown",
                file.getAbsolutePath());

        media.getMetadata().addListener((MapChangeListener<String, Object>) change -> {
            if (change.wasAdded()) {
                if ("title".equals(change.getKey())) {
                    song.setTitle(change.getValueAdded().toString());
                }
                if ("artist".equals(change.getKey())) {
                    song.setArtist(change.getValueAdded().toString());
                }
                if ("image".equals(change.getKey()) && change.getValueAdded() instanceof Image) {
                    song.setCover((Image) change.getValueAdded());
                }
            }
        });

        return song;
    }
}
