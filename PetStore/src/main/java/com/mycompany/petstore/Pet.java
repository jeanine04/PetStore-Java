package com.mycompany.petstore;

public class Pet extends PetStore {

    private String breed;
    private String hairColor;
    private int age;
    private boolean isVaccinated;

    public Pet() {
    }

    public Pet(String id, String name, double price, String breed, String hairColor, int age, boolean isVaccinated) {
        super(id, name, price);
        this.breed = breed;
        this.hairColor = hairColor;
        this.age = age;
        this.isVaccinated = isVaccinated;
    }

    public String getBreed() {
        return breed;
    }

    public void setBreed(String breed) {
        this.breed = breed;
    }

    public String getHairColor() {
        return hairColor;
    }

    public void setHairColor(String hairColor) {
        this.hairColor = hairColor;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public boolean isVaccinated() {
        return isVaccinated;
    }

    public void setVaccinated(boolean isVaccinated) {
        this.isVaccinated = isVaccinated;
    }

    public void makeSound() {
        System.out.println("The Pet Makes A Sound");
    }

    @Override
    public String toString() {
        return super.toString() + " | Pet{ Breed=" + breed + ", HairColor=" + hairColor + ", Age=" + age + ", IsVaccinated=" + isVaccinated + " }";
    }
}