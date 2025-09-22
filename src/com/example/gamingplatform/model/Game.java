package com.example.gamingplatform.model;

public class Game {
    private final int id;
    private final String title;
    private final String genre;

    public Game(int id, String title, String genre) {
        this.id = id;
        this.title = title;
        this.genre = genre;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getGenre() {
        return genre;
    }

    @Override
    public String toString() {
        return "Игра {ID=" + id + ", Название='" + title + "', Жанр='" + genre + "'}";
    }
}