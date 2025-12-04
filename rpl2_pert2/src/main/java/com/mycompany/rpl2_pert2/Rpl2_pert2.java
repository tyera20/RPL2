/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.rpl2_pert2;

/**
 *
 * @author azra
 */
public class Rpl2_pert2 {

    public static void main(String[] args) {
        User user = new User();
        
        user.login();
        user.logout();
        
        Seller seller = new Seller();
        seller.addProduct("Redvelvet");
        
        Buyer buyer = new Buyer();
        buyer.login();
        buyer.logout();
        
        Admin admin = new Admin();
        admin.login();
        admin.logout();
        admin.manageUser();
    }
}