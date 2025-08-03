package com.carlos.musicplayer.controllers;

import com.carlos.musicplayer.components.AudioBarsComponent;
import com.carlos.musicplayer.models.Song;
import com.carlos.musicplayer.services.Service;
import de.jensd.fx.glyphs.fontawesome.FontAwesomeIcon;
import de.jensd.fx.glyphs.fontawesome.FontAwesomeIconView;
import javafx.application.Platform;
import javafx.collections.ListChangeListener;
import javafx.fxml.Initializable;
import javafx.geometry.Bounds;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

import java.net.URL;
import java.util.ResourceBundle;

public class PlaylistController implements Initializable {
    public VBox songsContainer;
    public ScrollPane scrollpane;

    private final AudioBarsComponent audioBarsComponent = new AudioBarsComponent();
    private final ContextMenu contextMenu = new ContextMenu();

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        contextMenu.getStyleClass().add("song-context-menu");

        setEvents();
    }

    private void setEvents() {
        Service.getInstance().getPlaylistService().getSongs()
                .addListener((ListChangeListener<Song>) change-> {
                    render();
                    Platform.runLater(this::moveScrollPaneToCurrentSong);
                });

        Service.getInstance().getPlaylistService().currentSongProperty()
                .addListener((obs, oldSong, newSong) -> {
                    render();
                    moveScrollPaneToCurrentSong();
                });
    }

    private void render() {
        songsContainer.getChildren().clear();
        for (Song song: Service.getInstance().getPlaylistService().getSongs()) {
            songsContainer.getChildren().add(getSongItem(song));
        }
    }

    private void moveScrollPaneToCurrentSong() {
        int currentIndex = Service.getInstance().getPlaylistService().getCurrentIndex();
        Button songItem = (Button) songsContainer.getChildren().get(currentIndex);

        songItem.boundsInParentProperty().addListener((obs, oldVal, newVal) -> {
            if (oldVal.getMinY() != newVal.getMinY()) {
                Bounds viewportBounds = scrollpane.getViewportBounds();
                Bounds contentBounds = songsContainer.getBoundsInParent();
                Bounds nodeBounds = songItem.getBoundsInParent();

                double viewportHeight = viewportBounds.getHeight();
                double nodeTop = nodeBounds.getMinY();
                double contentHeight = contentBounds.getHeight();

                double vValue = nodeTop / (contentHeight - viewportHeight);
                vValue = Math.max(0, Math.min(vValue, 1));

                scrollpane.setVvalue(vValue);
            }
        });
    }

    private Button getSongItem(Song song) {
        Label songName = new Label();
        songName.textProperty().bind(song.titleProperty());

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        HBox layout = new HBox();
        layout.getChildren().addAll(songName, spacer);

        Button songItem = new Button();
        songItem.setMaxWidth(Double.MAX_VALUE);
        songItem.getStyleClass().add("song");
        songItem.setGraphic(layout);

        songItem.setOnAction(event -> {
            Service.getInstance().getPlaylistService().playSong(song);
        });

        if ((Service.getInstance().getPlaylistService().getCurrentSong() == song)) {
            layout.getChildren().add(audioBarsComponent);
            songItem.getStyleClass().add("active");
        } else {
            songItem.setOnContextMenuRequested(event -> {
                getContextMenu(song).show(songItem, event.getScreenX(), event.getScreenY());
            });
        }

        return songItem;
    }

    public ContextMenu getContextMenu(Song song) {
        contextMenu.getItems().clear();

        FontAwesomeIconView playIcon = new FontAwesomeIconView(FontAwesomeIcon.PLAY);
        playIcon.setSize("16");
        playIcon.getStyleClass().add("menu-item-icon");

        MenuItem playItem = new MenuItem("Play", playIcon);
        playItem.setOnAction(event -> {
            Service.getInstance().getPlaylistService().playSong(song);
        });

        FontAwesomeIconView playNextIcon = new FontAwesomeIconView(FontAwesomeIcon.LIST_OL);
        playNextIcon.setSize("16");
        playNextIcon.getStyleClass().add("menu-item-icon");

        MenuItem playNextItem = new MenuItem("Play next", playNextIcon);
        playNextItem.setOnAction(event -> {
            Service.getInstance().getPlaylistService().playNext(song);
        });

        FontAwesomeIconView removeIcon = new FontAwesomeIconView(FontAwesomeIcon.TRASH_ALT);
        removeIcon.setSize("16");
        removeIcon.getStyleClass().add("menu-item-icon");

        MenuItem removeItem = new MenuItem("Remove from playlist", removeIcon);
        removeItem.setOnAction(event -> {
            Service.getInstance().getPlaylistService().removeSong(song);
        });

        contextMenu.getItems().addAll(playItem, playNextItem, new SeparatorMenuItem(), removeItem);

        return contextMenu;
    }
}
