/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.la2_rpl2;

/**
 *
 * @author WELCOME
 */
public class Vehicle {
    private String brand;       // ENCAPSULATION (disembunyikan)

    public void setBrand(String brand) { // setter
        this.brand = brand;
    }

    public String getBrand() {  // getter
        return brand;
    }

    public void run() {         // method akan dioverride
        System.out.println("Vehicle is running...");
    }

    
}
