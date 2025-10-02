package com.pluralsight;

import java.util.Arrays;

public class TestStatistics {
    public static void main(String[] args) {
        int[] testScores = {100, 95, 90, 88, 87, 45, 10, 67, 98, 74};
        int sum = 0;
        for (int i = 0; i < testScores.length; i++) {
            sum += testScores[i];
        }
        double average = (double) sum / testScores.length;
        int highScore = testScores[0];
        for (int i = 1; i < testScores.length; i++) {
            if (testScores[i] > highScore) {
                highScore = testScores[i];
            }
            int lowScore = testScores[0];
             {
                if (testScores[i] < lowScore) {
                    lowScore = testScores[i];
                }
            }
        }
        int[] sortedScores = new int[testScores.length];
        for (int i = 0; i < testScores.length; i++) {
            sortedScores[i] = testScores[i];
        }
        Arrays.sort(sortedScores);
        double median;
        int middleIndex = sortedScores.length / 2;
        if (sortedScores.length % 2 == 0) {
            median = (sortedScores[middleIndex - 1] + sortedScores[middleIndex]) / 2.0; }
        else { median = sortedScores[middleIndex];
        }
        System.out.println("Average: " + average);
        System.out.println("High Score: " + highScore);
        System.out.println("Low Score: " + lowScore);