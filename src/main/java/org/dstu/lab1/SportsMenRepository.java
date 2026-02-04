package org.dstu.lab1;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class SportsMenRepository {

    private final static String FOOTBALL_PLAYERS_CSV_PATH = "src/org/dstu/lab1/static/football.csv";
    private final static String BASKETBALL_PLAYERS_CSV_PATH = "src/org/dstu/lab1/static/basket.csv";

    public List<Sportsmen> getAllSportsmen() {
        List<Sportsmen> allSportsmen = new ArrayList<>();

        allSportsmen.addAll(loadFootballPlayers());
        allSportsmen.addAll(loadBasketballPlayers());

        return allSportsmen;
    }

    private List<FootballPlayer> loadFootballPlayers() {
        List<FootballPlayer> players = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(FOOTBALL_PLAYERS_CSV_PATH))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] values = line.split(",");

                if (values.length < 4) continue;

                try {
                    String fullName = values[0].trim();
                    int age = Integer.parseInt(values[1].trim());
                    String teamName = values[2].trim();
                    String position = values[3].trim();

                    players.add(new FootballPlayer(fullName, age, teamName, position));
                } catch (NumberFormatException e) {
                    System.err.println("Ошибка парсинга числа в строке: " + line);
                }
            }
        } catch (IOException e) {
            System.err.println("Ошибка чтения файла футболистов: " + e.getMessage());
        }

        return players;
    }

    private List<BasketballPlayer> loadBasketballPlayers() {
        List<BasketballPlayer> players = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(BASKETBALL_PLAYERS_CSV_PATH))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] values = line.split(",");

                if (values.length < 4) continue;

                try {
                    String fullName = values[0].trim();
                    int age = Integer.parseInt(values[1].trim());
                    String teamName = values[2].trim();
                    int height = Integer.parseInt(values[3].trim());

                    players.add(new BasketballPlayer(fullName, age, teamName, height));
                } catch (NumberFormatException e) {
                    System.err.println("Ошибка парсинга числа в строке: " + line);
                }
            }
        } catch (IOException e) {
            System.err.println("Ошибка чтения файла баскетболистов: " + e.getMessage());
        }

        return players;
    }
}