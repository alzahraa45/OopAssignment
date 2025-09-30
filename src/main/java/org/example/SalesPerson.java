package org.example;

public class SalesPerson extends Employee{
    private double commission;
    public SalesPerson(int id, double baseSalary, String name) {
        super(id, baseSalary, name);
    }

    @Override
    public double calculateSalary() {
        return getBaseSalary()+commission;
    }
}
