package com.mycompany.petstore;

import java.util.ArrayList;
import java.util.Scanner;

public class StoreTest {

    public static void main(String[] args) {

        ArrayList<PetStore> items = new ArrayList<>();
        Scanner input = new Scanner(System.in);
        boolean running = true;

        System.out.println("--- Welcome to the PetStore Management System ---");

        while (running) {

            System.out.println("\nSelect an option:");
            System.out.println("1. Add a Cat");
            System.out.println("2. Add a Dog");
            System.out.println("3. Add Food");
            System.out.println("4. Add a Toy");
            System.out.println("5. Show All Data");
            System.out.println("6. Exit");
            System.out.println("7. Most Expensive Item");
            System.out.println("8. Count Objects");
            System.out.print("Choice: ");

            int choice = input.nextInt();
            input.nextLine();

            switch (choice) {

                case 1 -> {
                    System.out.print("Enter ID: ");
                    String id = input.nextLine();

                    System.out.print("Enter Name: ");
                    String name = input.nextLine();

                    System.out.print("Enter Price: ");
                    double price = input.nextDouble();
                    input.nextLine();

                    System.out.print("Breed: ");
                    String breed = input.nextLine();

                    System.out.print("Hair Color: ");
                    String color = input.nextLine();

                    System.out.print("Age: ");
                    int age = input.nextInt();

                    System.out.print("Is Vaccinated (true/false): ");
                    boolean vaccinated = input.nextBoolean();
                    input.nextLine();

                    System.out.print("Personality: ");
                    String personality = input.nextLine();

                    Cat cat = new Cat(id, name, price, breed, color, age, vaccinated, personality);
                    items.add(cat);
                    cat.makeSound();
                    System.out.println("Cat added successfully!");
                }

                case 2 -> {
                    System.out.print("Enter ID: ");
                    String id = input.nextLine();

                    System.out.print("Enter Name: ");
                    String name = input.nextLine();

                    System.out.print("Enter Price: ");
                    double price = input.nextDouble();
                    input.nextLine();

                    System.out.print("Breed: ");
                    String breed = input.nextLine();

                    System.out.print("Hair Color: ");
                    String hairColor = input.nextLine();

                    System.out.print("Age: ");
                    int age = input.nextInt();

                    System.out.print("Is Vaccinated (true/false): ");
                    boolean isVaccinated = input.nextBoolean();

                    System.out.print("Is Trained (true/false): ");
                    boolean isTrained = input.nextBoolean();
                    input.nextLine();

                    Dog dog = new Dog(id, name, price, breed, hairColor, age, isVaccinated, isTrained);
                    items.add(dog);
                    dog.makeSound();
                    System.out.println("Dog added successfully!");
                }

                case 3 -> {
                    System.out.print("Enter ID: ");
                    String id = input.nextLine();

                    System.out.print("Enter Name: ");
                    String name = input.nextLine();

                    System.out.print("Enter Price: ");
                    double price = input.nextDouble();
                    input.nextLine();

                    System.out.print("Category: ");
                    String category = input.nextLine();

                    System.out.print("Brand: ");
                    String brand = input.nextLine();

                    System.out.print("Expiry Date: ");
                    String expiry = input.nextLine();

                    System.out.print("Calories: ");
                    double calories = input.nextDouble();
                    input.nextLine();

                    Food food = new Food(id, name, price, category, brand, expiry, calories);
                    items.add(food);
                    System.out.println("Food added successfully!");
                }

                case 4 -> {
                    System.out.print("Enter ID: ");
                    String id = input.nextLine();

                    System.out.print("Enter Name: ");
                    String name = input.nextLine();

                    System.out.print("Enter Price: ");
                    double price = input.nextDouble();
                    input.nextLine();

                    System.out.print("Category: ");
                    String category = input.nextLine();

                    System.out.print("Brand: ");
                    String brand = input.nextLine();

                    System.out.print("Material: ");
                    String material = input.nextLine();

                    Toys toy = new Toys(id, name, price, category, brand, material);
                    items.add(toy);
                    System.out.println("Toy added successfully!");
                }

                case 5 -> {
                    System.out.println("\n--- CURRENT ITEMS ---");
                    for (PetStore item : items) {
                        System.out.println(item);
                        System.out.println("----------------------");
                    }
                }

                case 6 -> {
                    running = false;
                    System.out.println("Goodbye!!!");
                }

                case 7 -> {
                    PetStore expensive = mostExpensive(items);
                    if (expensive != null) {
                        System.out.println("\n--- Most Expensive Item ---");
                        System.out.println(expensive);
                    }
                }

                case 8 -> {
                    countObjects(items);
                }

                default -> System.out.println("Invalid Choice!");
            }
        }
    } // <-- end of main method

    // ✅ Methods are INSIDE the class, but OUTSIDE main
    public static PetStore mostExpensive(ArrayList<PetStore> items) {
        if (items.isEmpty()) {
            System.out.println("No items in the store.");
            return null;
        }

        PetStore most = items.get(0);
        for (PetStore item : items) {
            if (item.getPrice() > most.getPrice()) {
                most = item;
            }
        }
        return most;
    }

    public static void countObjects(ArrayList<PetStore> items) {
        int catCount = 0;
        int dogCount = 0;
        int foodCount = 0;
        int toyCount = 0;

        for (PetStore item : items) {
            if (item instanceof Cat) catCount++;
            else if (item instanceof Dog) dogCount++;
            else if (item instanceof Food) foodCount++;
            else if (item instanceof Toys) toyCount++;
        }

        System.out.println("\n--- Object Count ---");
        System.out.println("Cats  : " + catCount);
        System.out.println("Dogs  : " + dogCount);
        System.out.println("Food  : " + foodCount);
        System.out.println("Toys  : " + toyCount);
        System.out.println("Total : " + items.size());
    }

} // <-- end of StoreTest class