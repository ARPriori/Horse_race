package com.example;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        List<Horse> horses = new ArrayList<>();
        List<Horse> rankedHorses = new ArrayList<>();

        // inizializzo 10 cavalli
        for (int i = 0; i < 10; i++) {
            horses.add(new Horse(rankedHorses));
        }

        // faccio partire 10 cavalli
        for (Horse horse : horses) {
            horse.start();
        }

        System.out.println("I cavalli stanno correndo...");

        for (Horse horse : horses) {
            horse.join();
        }

        // Mostra la classifica finale
        System.out.println("Classifica finale:");
        for (Horse horse : rankedHorses) {
            System.out.println("Cavallo ID: " + horse.getIdCode() + " - Tempo in ms: " + horse.getTiming());
        }
    }
}