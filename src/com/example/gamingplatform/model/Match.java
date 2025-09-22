package com.example.gamingplatform.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Match {
    private final int id;
    private final Game game;
    private final Player player;
    private final LocalDateTime matchTime;
    private final int score;

    public Match(int id, Game game, Player player, LocalDateTime matchTime, int score) {
        this.id = id;
        this.game = game;
        this.player = player;
        this.matchTime = matchTime;
        this.score = score;
    }

    public int getId() {
        return id;
    }

    public Game getGame() {
        return game;
    }

    public Player getPlayer() {
        return player;
    }

    public LocalDateTime getMatchTime() {
        return matchTime;
    }

    public int getScore() {
        return score;
    }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        return "Матч {ID=" + id + ", Игра='" + game.getTitle() + "', Игрок='" + player.getNickname() + "', Счет=" + score + ", Время=" + matchTime.format(formatter) + '}';
    }
}