/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.vehicleregister.model;

/**
 *
 * @author jooan
 */
public class Vehicle {
    //Set variables
    private String brand;
    private String model;
    private String type;
    private String licenseplate;
    
    
    //Constructor
    public Vehicle(String brand, String model, String type, String licenseplate) {
        this.brand = brand;
        this.model = model;
        this.type = type;
        this.licenseplate = licenseplate;
    }   
    
    //Getters Setters

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getLicenseplate() {
        return licenseplate;
    }

    public void setLicenseplate(String licenseplate) {
        this.licenseplate = licenseplate;
    }

    //Functions
    //Method used to write on file
    public String toStringWrite() {
        return this.getBrand()+";"+this.getModel()+";"+this.getType()+";"+this.getLicenseplate()+";";
    }
    //Method used when printin extras , useless this class, usefull on sons of this class
    public String toStringExtra() {
        return "";
    }
    
    
    
    
    
}
