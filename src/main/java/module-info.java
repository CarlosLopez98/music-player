module com.carlos.musicplayer {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.carlos.musicplayer to javafx.fxml;
    exports com.carlos.musicplayer;
}