package com.mycompany.petstore;

public class Dog extends Pet {

    private boolean isTrained;

    public Dog() {
    }

    public Dog(String id, String name, double price, String breed, String hairColor, int age, boolean isVaccinated, boolean isTrained) {
        super(id, name, price, breed, hairColor, age, isVaccinated);
        this.isTrained = isTrained;
    }

    public boolean isTrained() {
        return isTrained;
    }

    public void setTrained(boolean isTrained) {
        this.isTrained = isTrained;
    }

    @Override
    public void makeSound() {
        System.out.println("Woof");
    }

    @Override
    public String toString() {
        return super.toString() + " | Dog{ IsTrained=" + isTrained + " }";
    }
}
