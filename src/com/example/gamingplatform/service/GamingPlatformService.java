package com.example.gamingplatform.service;

import com.example.gamingplatform.model.Game;
import com.example.gamingplatform.model.Match;
import com.example.gamingplatform.model.Player;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class GamingPlatformService {
    private final List<Game> games = new ArrayList<>();
    private final List<Player> players = new ArrayList<>();
    private final List<Match> matches = new ArrayList<>();

    public void addGame(Game game) { this.games.add(game); }
    public void addPlayer(Player player) { this.players.add(player); }
    public void addMatch(Match match) { this.matches.add(match); }

    public List<Match> findMatchesByPlayer(Player player) {
        return matches.stream()
                .filter(match -> match.getPlayer().getId() == player.getId())
                .collect(Collectors.toList());
    }

    public List<Game> filterGamesByGenre(String genre) {
        return games.stream()
                .filter(game -> game.getGenre().equalsIgnoreCase(genre))
                .collect(Collectors.toList());
    }
}
