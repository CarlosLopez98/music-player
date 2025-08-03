package com.carlos.musicplayer.utils;

import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.File;
import java.util.List;

public class FileLoader {

    public static List<File> loadMusicFiles() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Choose songs");
        fileChooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter("Audio files", "*.mp3", "*.wav", "*.aac")
        );

        return fileChooser.showOpenMultipleDialog(new Stage());
    }
}
