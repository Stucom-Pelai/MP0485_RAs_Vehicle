/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.vehicleregister;

import com.mycompany.vehicleregister.model.Car;
import com.mycompany.vehicleregister.model.Motorbike;
import com.mycompany.vehicleregister.model.Vehicle;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author jooan
 */
public class FileAddOns {
    //Create these private static variables so i can use them through out the class
    private static String separator = File.separator;
    
    private static String folderRoute= System.getProperty("user.dir");
    
    private static String filesRoute= folderRoute+separator+"Files";
    
    private static String registerRoute= filesRoute+separator+"register.txt";
    
    //Method to start app (creates folder, file and reads file)
    
    public static void startApp(ArrayList <Vehicle> stock){
        
        File files = new File (filesRoute);
        
        if(!files.exists()){
            files.mkdir();
        }
        
        File register = new File(registerRoute);
        
   
        if(!register.exists()){
            try {
                register.createNewFile();
            } catch (IOException ex) {
                Logger.getLogger(FileAddOns.class.getName()).log(Level.SEVERE, null, ex);
            }
            //If file exists read.
        }else{
            try {
                readFile(stock);
            } catch (IOException ex) {
                Logger.getLogger(FileAddOns.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        
    }
    
    //Gets array list, clears it and reads file
    public static void readFile(ArrayList <Vehicle> stock) throws IOException{
        
        stock.clear();
        
        File files = new File (filesRoute);
        
        if(!files.exists()){
            files.mkdir();
        }
        
        File register = new File(registerRoute);
        
        if(!register.exists()){
            try {
                register.createNewFile();
            } catch (IOException ex) {
                Logger.getLogger(FileAddOns.class.getName()).log(Level.SEVERE, null, ex);
            }
            
        }else{
        }
    
        try {
            
            FileReader fr= new FileReader(register);
            BufferedReader br= new BufferedReader(fr);
            
            String line ="";
            //Read line until null
            while((line=br.readLine())!=null){
                
                String data[]=line.split(";");
                //Detect type of vehicle , creates it and adds in array.
                if(data[2].equalsIgnoreCase("car")){
                    Car car = new Car(data[0],data[1],data[2],data[3],Integer.parseInt(data[4]));
                    stock.add(car);
                    
                }else{
                    Motorbike motorbike = new Motorbike(data[0],data[1],data[2],data[3],Integer.parseInt(data[4]));
                    stock.add(motorbike);
                }
                
            }
            
            br.close();
            fr.close();
        } catch (FileNotFoundException ex) {
            Logger.getLogger(FileAddOns.class.getName()).log(Level.SEVERE, null, ex);
        }
    
        
    
    }
    
    //Gets array, puts all info in single string and writes it on file.
    public static void writeFile(ArrayList <Vehicle> stock){
        
        File files = new File (filesRoute);
        
        if(!files.exists()){
            files.mkdir();
        }
        
        File register = new File(registerRoute);
        
        if(!register.exists()){
            try {
                register.createNewFile();
            } catch (IOException ex) {
                Logger.getLogger(FileAddOns.class.getName()).log(Level.SEVERE, null, ex);
            }
            
        }else{
        }
        
        FileWriter fw;
        try {
            
            fw = new FileWriter(register);
            BufferedWriter bw = new BufferedWriter (fw);
            
            String data="";
            //Collect all info on single string
            for(Vehicle vehicle: stock){
                
                data=data+vehicle.toStringWrite()+"\n";
                
            }
            //Write on file
            bw.write(data);
            bw.flush();
            bw.close();
            fw.flush();
            fw.close();
            
        } catch (IOException ex) {
            Logger.getLogger(FileAddOns.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        
        
    }
    
    public static void deleteRegister(ArrayList <Vehicle> stock) {
    
        File register = new File (registerRoute);
        
        if(register.exists()){
            register.delete();
        }
        
        
    
}
    
}
