package com.example.gamingplatform;

import com.example.gamingplatform.model.Game;
import com.example.gamingplatform.model.Match;
import com.example.gamingplatform.model.Player;
import com.example.gamingplatform.service.GamingPlatformService;
import com.example.gamingplatform.ui.ConsoleUI;

import java.time.LocalDateTime;

public class Application {

    public static void main(String[] args) {
        System.out.println("--- Запуск Игровой Платформы ---");

        GamingPlatformService service = new GamingPlatformService();
        ConsoleUI ui = new ConsoleUI(service);

        setupInitialData(service);

        Player playerToFind = new Player(1, "ProGamer123");
        ui.showMatchesForPlayer(playerToFind);

        ui.showGamesByGenre("RPG");
    }

    private static void setupInitialData(GamingPlatformService service) {
        Game game1 = new Game(1, "The Witcher 3: Wild Hunt", "RPG");
        Game game2 = new Game(2, "Cyberpunk 2077", "RPG");
        Game game3 = new Game(3, "Counter-Strike 2", "Shooter");
        service.addGame(game1);
        service.addGame(game2);
        service.addGame(game3);

        Player player1 = new Player(1, "ProGamer123");
        Player player2 = new Player(2, "MegaKill");
        service.addPlayer(player1);
        service.addPlayer(player2);

        service.addMatch(new Match(101, game1, player1, LocalDateTime.of(2025, 8, 10, 15, 30), 5000));
        service.addMatch(new Match(102, game3, player2, LocalDateTime.of(2025, 8, 11, 20, 0), 25));
        service.addMatch(new Match(103, game3, player1, LocalDateTime.of(2025, 8, 11, 20, 0), 15));
    }
}