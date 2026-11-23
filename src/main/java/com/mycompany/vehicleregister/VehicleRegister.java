/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.vehicleregister;

import com.mycompany.vehicleregister.controller.VehicleController;
import java.awt.EventQueue;

/**
 *
 * @author jooan
 */
public class VehicleRegister {

    public static void main(String[] args) {
        
        EventQueue.invokeLater(() -> new Menu(new VehicleController()).setVisible(true));
    }
}
