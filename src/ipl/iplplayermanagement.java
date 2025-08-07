package ipl;

import java.util.Scanner;

public class iplplayermanagement {
    private Scanner scanner = new Scanner(System.in);

    public int displayMenuAndGetChoice() {
        System.out.println("\n--- IPL Player Management ---");
        System.out.println("1. Add Player");
        System.out.println("2. View Players");
        System.out.println("3. Exit");
        System.out.print("Enter your choice: ");
        return scanner.nextInt();
    }

    public Player getPlayerDetails() {
        System.out.print("Enter ID: ");
        int id = scanner.nextInt();
        scanner.nextLine(); // Clear newline

        System.out.print("Enter Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Team: ");
        String team = scanner.nextLine();

        System.out.print("Enter Role: ");
        String role = scanner.nextLine();

        System.out.print("Enter Runs: ");
        int runs = scanner.nextInt();
        scanner.nextLine(); // Clear newline

        System.out.print("Enter Wickets: ");
        int wickets = scanner.nextInt();
        scanner.nextLine(); // Clear newline

        return new Player(id, name, team, role, runs, wickets);
    }

    public void displayPlayer(Player player) {
        System.out.println(player);
    }

    public void displayMessage(String message) {
        System.out.println(message);
    }
}
