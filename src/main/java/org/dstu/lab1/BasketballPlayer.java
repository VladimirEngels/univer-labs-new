package org.dstu.lab1;

public class BasketballPlayer extends Sportsmen implements Comparable<BasketballPlayer> {

    private int height;

    public BasketballPlayer(int height) {
        this.height = height;
    }

    public BasketballPlayer(String fullName, int age, String teamName, int height) {
        super(fullName, age, teamName);
        this.height = height;
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    @Override
    public void playMatch() {
        System.out.println(getFullName() + " play basketball");
    }

    @Override
    public String getRole() {
        return getFullName() + " - Basketball player (height = " + getHeight() + ")";
    }

    @Override
    public int compareTo(BasketballPlayer o) {
        return Integer.compare(this.height, o.height);
    }
}
