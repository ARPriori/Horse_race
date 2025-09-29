package com.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Horse extends Thread{
    private static final int MAX_PROGRESS = 100;
    private final Random r = new Random();
    private static int count = 0;
    private static List<Horse> ranking = new ArrayList<>();

    private int advance = 0;
    private float timing = 0;
    private int idCode;
    
    public Horse(List<Horse> rankedHorses) {
        ranking = rankedHorses;
        this.idCode = count;
        count++;
    }

    @Override
    public void run() {
        while (advance < MAX_PROGRESS) {
            
            int randomTime = r.nextInt(300) + 100;

            try {
                Thread.sleep(randomTime);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            timing += randomTime;

            advance += r.nextInt(5); //avanza di una lunghezza random
            if (advance > MAX_PROGRESS) advance = MAX_PROGRESS;
        }

        //inserimento nella classifica
        synchronized (ranking) {
            ranking.add(this);
            ranking.sort((h1, h2) -> Float.compare(h1.timing, h2.timing));
        }
    }

    public int getAdvance() {
        return advance;
    }

    public int getIdCode(){
        return idCode;
    }

    public float getTiming(){
        return timing;
    }
    
}
