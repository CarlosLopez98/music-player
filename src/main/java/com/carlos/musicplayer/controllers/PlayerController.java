package com.carlos.musicplayer.controllers;

import com.carlos.musicplayer.services.Service;
import com.carlos.musicplayer.utils.TimeFormatter;
import de.jensd.fx.glyphs.fontawesome.FontAwesomeIcon;
import de.jensd.fx.glyphs.fontawesome.FontAwesomeIconView;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Region;
import javafx.util.Duration;

import java.net.URL;
import java.util.ResourceBundle;

public class PlayerController implements Initializable {
    public ImageView coverImage;
    public Label currentTimeLbl;
    public Label fullTimeLbl;
    public Button repeatBtn;
    public Button previousBtn;
    public Button playBtn;
    public Button nextBtn;
    public Button shuffleBtn;
    public Slider timeSlider;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        // Slider
        timeSlider.setMin(0);

        setListeners();
        setEvents();
    }

    private void setEvents() {
        repeatBtn.setOnAction(event -> onRepeatAction());
        previousBtn.setOnAction(event -> onPreviousAction());
        playBtn.setOnAction(event -> onPlayAction());
        nextBtn.setOnAction(event -> onNextAction());
        shuffleBtn.setOnAction(event -> onShuffleAction());

        // Slider
        timeSlider.setOnMousePressed(event -> {
            double mouseX = event.getX();
            double value = (mouseX / timeSlider.getWidth()) * timeSlider.getMax();
            timeSlider.setValue(value);

            Service.getInstance().getPlayerService().seek(Duration.seconds(timeSlider.getValue()));
        });
    }

    private void setListeners() {
        Service.getInstance().getPlaylistService().currentSongProperty()
                        .addListener((obs, oldSong, newSong) -> {
                            coverImage.imageProperty().bind(newSong.coverProperty());
                            if (coverImage.getImage() == null) {
                                Image image = new Image(getClass().getResource("/images/defaultCover.png").toExternalForm());
                                coverImage.imageProperty().unbind();
                                coverImage.setImage(image);
                            }
                        });

        Service.getInstance().getPlayerService().playingProperty()
                .addListener((obs, wasPlaying, isNowPlaying) -> {
                    if (isNowPlaying) {
                        FontAwesomeIconView pauseIcon = new FontAwesomeIconView();
                        pauseIcon.setIcon(FontAwesomeIcon.PAUSE);
                        pauseIcon.setSize("24");
                        playBtn.setGraphic(pauseIcon);
                    } else {
                        FontAwesomeIconView playIcon = new FontAwesomeIconView();
                        playIcon.setIcon(FontAwesomeIcon.PLAY);
                        playIcon.setSize("24");
                        playBtn.setGraphic(playIcon);
                    }
                });

        Service.getInstance().getPlayerService().repeatingProperty()
                .addListener((obs, wasRepeating, isRepeating) -> {
                    if (isRepeating) {
                        repeatBtn.getStyleClass().add("active-btn");
                    } else {
                        repeatBtn.getStyleClass().remove("active-btn");
                    }
                });

        Service.getInstance().getPlayerService().shuffleProperty()
                .addListener((obs, wasShuffled, isShuffled) -> {
                    if (isShuffled) {
                        Service.getInstance().getPlaylistService().shuffle();
                        shuffleBtn.getStyleClass().add("active-btn");
                    } else {
                        Service.getInstance().getPlaylistService().originalOrder();
                        shuffleBtn.getStyleClass().remove("active-btn");
                    }
                });

        Service.getInstance().getPlayerService().readyProperty()
                .addListener((obs, wasReady, isReady) -> {
                    if (isReady) {
                        timeSlider.setMax(Service.getInstance().getPlaylistService().getCurrentSong().getDuration().toSeconds());
                        fullTimeLbl.setText(TimeFormatter.formatTime(Service.getInstance().getPlaylistService().getCurrentSong().getDuration()));
                    }
                });

        Service.getInstance().getPlayerService().currentTimeProperty()
                .addListener((obs, oldTime, newTime) -> {
                    if (!timeSlider.isValueChanging()) {
                        timeSlider.setValue(newTime.toSeconds());
                        currentTimeLbl.setText(TimeFormatter.formatTime(newTime));
                    }
                });

        timeSlider.valueProperty().addListener((obs, oldVal, newVal) -> {
            Region track = (Region) timeSlider.lookup(".track");
            if (track != null) {
                double percentage = newVal.doubleValue() / timeSlider.getMax();
                track.setStyle(String.format(
                        "-fx-background-color: linear-gradient(to right, #0dc1a9 0%%, #0dc1a9 %.2f%%, #e6e6e6 %.2f%%, #e6e6e6 100%%);",
                        percentage * 100, percentage * 100
                ));
            }
        });

        timeSlider.valueChangingProperty().addListener((obs, wasChanging, isChanging) -> {
            if (!isChanging) {
                Service.getInstance().getPlayerService().seek(Duration.seconds(timeSlider.getValue()));
            }
        });
    }

    private void onRepeatAction() {
        Service.getInstance().getPlayerService().changeRepeating();
    }

    private void onPreviousAction() {
        Service.getInstance().getPlaylistService().previousSong();
    }

    private void onPlayAction() {
        boolean playing = Service.getInstance().getPlayerService().isPlaying();
        if (playing) {
            Service.getInstance().getPlayerService().pause();
        } else {
            Service.getInstance().getPlayerService().resume();
        }
    }

    private void onNextAction() {
        Service.getInstance().getPlaylistService().nextSong();
    }

    private void onShuffleAction() {
        Service.getInstance().getPlayerService().changeShuffle();
    }
}
