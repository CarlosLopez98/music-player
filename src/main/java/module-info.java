module com.carlos.musicplayer {
    requires javafx.fxml;
    requires javafx.media;
    requires de.jensd.fx.glyphs.fontawesome;
    requires javafx.controls;


    opens com.carlos.musicplayer to javafx.fxml;
    exports com.carlos.musicplayer;
    exports com.carlos.musicplayer.controllers;
    exports com.carlos.musicplayer.models;
    exports com.carlos.musicplayer.services;
    exports com.carlos.musicplayer.utils;
}