package com.carlos.musicplayer.controllers;

import com.carlos.musicplayer.models.Song;
import com.carlos.musicplayer.models.SongFactory;
import com.carlos.musicplayer.services.Service;
import com.carlos.musicplayer.utils.FileLoader;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

import java.io.File;
import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

public class MainController implements Initializable {
    public Button menuBtn;
    public Label songTitleLbl;
    public Label artistLbl;
    public Button addSongBtn;

    private final SongFactory songFactory = new SongFactory();

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        Service.getInstance().getPlaylistService()
                .currentSongProperty().addListener((obs, oldVal, newVal) -> {
                    if (newVal != null) {
                        songTitleLbl.textProperty().bind(newVal.titleProperty());
                        artistLbl.textProperty().bind(newVal.artistProperty());
                    }
        });

        setEvents();
    }

    private void setEvents() {
        addSongBtn.setOnAction(event -> onAddSongEvent());
    }

    private void onAddSongEvent() {
        List<File> files = FileLoader.loadMusicFiles();

        if (files != null) {
           for (File file: files) {
               Song song = songFactory.createFromFile(file);
               Service.getInstance().getPlaylistService().addSong(song);
           }
        }
    }
}
