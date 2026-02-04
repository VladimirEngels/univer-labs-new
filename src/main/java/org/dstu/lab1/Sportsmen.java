package org.dstu.lab1;

public abstract class Sportsmen implements SportsActivity {

    private String fullName;
    private int age;
    private String teamName;

    public Sportsmen() {
    }

    public Sportsmen(String fullName, int age, String teamName) {
        this.fullName = fullName;
        this.age = age;
        this.teamName = teamName;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getTeamName() {
        return teamName;
    }

    public void setTeamName(String teamName) {
        this.teamName = teamName;
    }
}
