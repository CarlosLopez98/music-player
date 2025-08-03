package com.carlos.musicplayer.utils;

import javafx.util.Duration;

public class TimeFormatter {
    public static String formatTime(Duration duration) {
        int minutes = (int) duration.toMinutes();
        int seconds = (int) duration.toSeconds() % 60;
        return String.format("%02d:%02d", minutes, seconds);
    }
}
