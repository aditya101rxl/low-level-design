package tictactoe.observer;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import tictactoe.Game;
import tictactoe.models.Player;

public class Scoreboard implements GameObserver{
    private final Map<Player, Integer> scores;

    public Scoreboard() {
        scores = new ConcurrentHashMap<>();
    }

    @Override
    public void update(Game game) {
        if (game.getWinner() != null) {
            scores.put(game.getWinner(), scores.getOrDefault(game.getWinner(), 0) + 1);
        }
    }

    public void printScores() {
        System.out.println("\n-----------Overall Game Score----------");
        if (scores.isEmpty()) {
            System.out.println("No games with a winner have played yet.");
            return;
        }
        scores.forEach((player, score) ->  {
            System.out.println("Player: " + player.getName() + " wins: " + score);
        });
        System.out.println("\n---------------------------------------");
    }
}
