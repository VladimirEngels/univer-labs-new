package org.example;


import org.dstu.lab1.BasketballPlayer;
import org.dstu.lab1.FootballPlayer;
import org.dstu.lab2.ListRepository;
import org.dstu.lab2.Repository;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        Repository<FootballPlayer> footballRepo = new ListRepository<FootballPlayer>();
        Repository<BasketballPlayer> basketballRepo = new ListRepository<BasketballPlayer>();

        footballRepo.add(new FootballPlayer("fullName", 30, "teamName", "position"));
        footballRepo.add(new FootballPlayer("fullName", 25, "teamName", "position"));
        footballRepo.add(new FootballPlayer("fullName", 22, "teamName", "position"));

        List<FootballPlayer> players = footballRepo.findAll();
        System.out.println(players.stream().sorted().toList());
    }
}