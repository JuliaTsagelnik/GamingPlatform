package com.example.gamingplatform.ui;

import com.example.gamingplatform.model.Game;
import com.example.gamingplatform.model.Match;
import com.example.gamingplatform.model.Player;
import com.example.gamingplatform.service.GamingPlatformService;

import java.util.List;

public class ConsoleUI {
    private final GamingPlatformService service;

    public ConsoleUI(GamingPlatformService service) {
        this.service = service;
    }

    public void showMatchesForPlayer(Player player) {
        System.out.println("\n--- Поиск матчей для игрока: " + player.getNickname() + " ---");
        List<Match> matches = service.findMatchesByPlayer(player);
        if (matches.isEmpty()) {
            System.out.println("Матчей не найдено.");
        } else {
            matches.forEach(System.out::println);
        }
    }

    public void showGamesByGenre(String genre) {
        System.out.println("\n--- Фильтрация игр по жанру: '" + genre + "' ---");
        List<Game> games = service.filterGamesByGenre(genre);
        if (games.isEmpty()) {
            System.out.println("Игр в этом жанре не найдено.");
        } else {
            games.forEach(System.out::println);
        }
    }
}