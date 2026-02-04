package org.dstu.lab1;

public class FootballPlayer extends Sportsmen implements Comparable<FootballPlayer> {

    private String position;

    public FootballPlayer(String position) {
        this.position = position;
    }

    public FootballPlayer(String fullName, int age, String teamName, String position) {
        super(fullName, age, teamName);
        this.position = position;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    @Override
    public void playMatch() {
        System.out.println(getFullName() + " play football");
    }

    @Override
    public String getRole() {
        return getFullName() + " - Basketball player (position = " + getPosition() + ")";
    }

    @Override
    public int compareTo(FootballPlayer o) {
        return Integer.compare(this.getAge(), o.getAge());
    }

    @Override
    public String toString() {
        return "FootballPlayer{" +
                "position='" + position + '\'' +
                "teamName='" + getTeamName() + '\'' +
                "age='" + getAge() + '\'' +
                "fullName='" + getFullName() + '\'' +
                '}';
    }
}
