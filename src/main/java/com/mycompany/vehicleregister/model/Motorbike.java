/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.vehicleregister.model;

/**
 *
 * @author jooan
 */
public class Motorbike extends Vehicle{
    //Extra variable
    private int motorCylinders;

    public Motorbike(String brand, String model, String type, String licenseplate,int motorCylinders) {
        super(brand, model, type, licenseplate);
        this.motorCylinders=motorCylinders;
    }
    
    //getters setters

    public int getMotorCylinders() {
        return motorCylinders;
    }

    public void setMotorCylinders(int motorCylinders) {
        this.motorCylinders = motorCylinders;
    }
    
    //funciones
    //Add extras of this class to write on file
    @Override
    public String toStringWrite() {
        return super.toStringWrite()+this.getMotorCylinders()+";"; // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/OverriddenMethodBody
    }
    //Return extras of this class
    @Override
    public String toStringExtra() {
        return "Motor cylinders: "+this.getMotorCylinders(); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/OverriddenMethodBody
    }
    
    
    
    
}
