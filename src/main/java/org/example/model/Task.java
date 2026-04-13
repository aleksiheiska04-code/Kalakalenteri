package org.example.model;

public class Task {

    private String fish;
    private String lake;
    private double weight;

    public Task(String fish, String lake, double weight) {
        this.fish = fish;
        this.lake = lake;
        this.weight = weight;
    }

    public String getFish() { return fish; }
    public String getLake() { return lake; }
    public double getWeight() { return weight; }

    public void setFish(String fish) { this.fish = fish; }
    public void setLake(String lake) { this.lake = lake; }
    public void setWeight(double weight) { this.weight = weight; }
}