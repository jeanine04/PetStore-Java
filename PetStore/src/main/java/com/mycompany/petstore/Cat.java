package com.mycompany.petstore;

public class Cat extends Pet {

    private String personality;

    public Cat() {
    }

    public Cat(String id, String name, double price, String breed, String hairColor, int age, boolean isVaccinated, String personality) {
        super(id, name, price, breed, hairColor, age, isVaccinated);
        this.personality = personality;
    }

    public String getPersonality() {
        return personality;
    }

    public void setPersonality(String personality) {
        this.personality = personality;
    }

    @Override
    public void makeSound() {
        System.out.println("Meow");
    }

    @Override
    public String toString() {
        return super.toString() + " | Cat{ Personality=" + personality + " }";
    }
}
