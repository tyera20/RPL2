/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.la2_rpl2;

/**
 *
 * @author WELCOME
 */
public class Car  extends Vehicle{
     @Override
    public void run() { // overriding -> POLYMORPHISM
        System.out.println(getBrand() + " Car is running fast!");
    }
    
}
