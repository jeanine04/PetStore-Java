package com.mycompany.petstore;

public class Toys extends Supplies {

    private String material;

    public Toys() {
    }

    public Toys(String id, String name, double price, String category, String brand, String material) {
        super(id, name, price, category, brand);
        this.material = material;
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }

    @Override
    public String toString() {
        return super.toString() + " | Toys{ Material=" + material + " }";
    }
}