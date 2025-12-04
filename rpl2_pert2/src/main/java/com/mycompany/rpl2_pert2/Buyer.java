/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.rpl2_pert2;

/**
 *
 * @author WELCOME
 */
public class Buyer extends User {
    @Override
    public void login(){
        System.out.println("Buyer melakukan Login");
    }
    
    @Override
    public void logout(){
        System.out.println("Buyer melakakukan Logout");
    }
}