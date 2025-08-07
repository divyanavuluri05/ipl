package ipl;

import java.util.ArrayList;
import java.util.List;

public class PlayerController {
    private List<Player> players = new ArrayList<>();
    private PlayerView view = new PlayerView();

    public void start() {
        while (true) {
            int choice = view.displayMenuAndGetChoice();
            switch (choice) {
                case 1:
                    addPlayer();
                    break;
                case 2:
                    viewPlayers();
                    break;
                case 3:
                    view.displayMessage("Exiting...");
                    return;
                default:
                    view.displayMessage("Invalid choice. Please try again.");
            }
        }
    }

    private void addPlayer() {
        Player player = view.getPlayerDetails();
        players.add(player);
        view.displayMessage("Player added successfully.");
    }

    private void viewPlayers() {
        if (players.isEmpty()) {
            view.displayMessage("No players to display.");
        } else {
            for (Player player : players) {
                view.displayPlayer(player);
            }
        }
    }
}
