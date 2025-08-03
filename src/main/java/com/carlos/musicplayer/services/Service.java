package com.carlos.musicplayer.services;

public class Service {
    private static Service instance;
    private final PlayerService playerService;
    private final PlaylistService playlistService;

    private Service() {
        playerService = new PlayerService();
        playlistService = new PlaylistService();
    }

    public static Service getInstance() {
        if (instance == null) {
            instance = new Service();
        }
        return instance;
    }

    public PlayerService getPlayerService() {
        return playerService;
    }

    public PlaylistService getPlaylistService() {
        return playlistService;
    }
}
