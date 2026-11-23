/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.vehicleregister.model;

/**
 *
 * @author jooan
 */
public class Car extends Vehicle{
    //Extra variable
    private int numberSeats;

    public Car(String brand, String model, String type, String licenseplate,int numberSeats) {
        super(brand, model, type, licenseplate);
        this.numberSeats=numberSeats;
    }
    
    //GETTERS SETTERS

    public int getNumberSeats() {
        return numberSeats;
    }

    public void setNumberSeats(int numberSeats) {
        this.numberSeats = numberSeats;
    }
    
    //FUNCTION
    //Add extras of this class to write on file
    @Override
    public String toStringWrite() {
        return super.toStringWrite()+this.getNumberSeats()+";"; 
    }
    //Return extras of this class
    @Override
    public String toStringExtra() {
        return "Number of seats: "+this.numberSeats; // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/OverriddenMethodBody
    }
    
    
    
    
}
