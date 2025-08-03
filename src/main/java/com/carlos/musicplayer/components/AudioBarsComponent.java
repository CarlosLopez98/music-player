package com.carlos.musicplayer.components;

import javafx.animation.*;
import javafx.geometry.Pos;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.util.Duration;

import java.util.Random;

public class AudioBarsComponent extends HBox {
    private final int NUM_BARS = 4;
    private final int BAR_WIDTH = 4;
    private final int MAX_HEIGHT = 16;
    private final int MIN_HEIGHT = 0;
    private final int DURATION = 500;

    private final Random random = new Random();
    private double[] steps;

    private final Rectangle[] bars = new Rectangle[NUM_BARS];
    private final Timeline animation;

    public AudioBarsComponent() {
        super(2);
        setAlignment(Pos.BOTTOM_CENTER);

        // Create bars
        for (int i = 0; i < NUM_BARS; i++) {
            Rectangle bar = new Rectangle(BAR_WIDTH, MIN_HEIGHT);
            bar.setFill(Color.web("#0dc1a9"));
            bar.setArcWidth(BAR_WIDTH);
            bar.setArcHeight(4);
            bars[i] = bar;
            this.getChildren().add(bar);
        }

        // Timeline that updates the heights every 200ms
        animation = new Timeline();
        animation.setCycleCount(Timeline.INDEFINITE);

        setSteps(NUM_BARS);

        for (int i = 0; i < NUM_BARS; i++) {
            Rectangle bar = bars[i];

            KeyFrame initFrame = new KeyFrame(Duration.ZERO, new KeyValue(bar.heightProperty(), MIN_HEIGHT + steps[i] * (MAX_HEIGHT - MIN_HEIGHT)));
            KeyFrame maxFrame = new KeyFrame(Duration.millis(DURATION - DURATION * steps[i]), new KeyValue(bar.heightProperty(), MAX_HEIGHT));
            KeyFrame minFrame = new KeyFrame(Duration.millis(DURATION * 2), new KeyValue(bar.heightProperty(), MIN_HEIGHT));

            animation.getKeyFrames().addAll(initFrame, maxFrame, minFrame);
        }

        animation.play();
    }

    public void pauseAnimation() {
        animation.pause();

        for (Rectangle bar: bars) {
            bar.setHeight(MIN_HEIGHT);
            bar.setTranslateY(0);
        }
    }

    public void setSteps(int parts) {
        steps = new double[parts];
        double fraction = 2 * Math.PI / parts;

        for (int i = 0; i < parts; i++) {
            steps[i] = (Math.sin(i * fraction) + 1) / 2;
        }
    }
}
