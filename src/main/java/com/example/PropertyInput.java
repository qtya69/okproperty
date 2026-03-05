/*
* File: Toga.java
* Author: Sallai András
* Copyright: 2026, Sallai András
* Group: szit.hu
* Date: 2026-03-03
* Github: https://github.com/oktatrefakt/
* Licenc: MIT
* ---------------------------------------
* File: PropertyInput.java
* Refaktorálta: Traxler Koppány
* Csoport: II-N
* Dátum: 2026-03-05
*/

package com.example;

import java.util.Scanner;

/*
A PropertyInput bekéri egy ingatlan 3 adatát. 
Település (city), cím (address), irányítószáma (zip) */
public class PropertyInput {
    
    public void readData() {
        /*
        A try(){} szerkezet catch ág nélkül
        csak arra való, hogy a sima zárójelben () 
        megnyitott objektum, a {} blokk végére
        automatikusan bezárja.  */
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Ingatlan települése: ");
            String cityInput = scanner.nextLine();
            
            System.out.print("Ingatlan címe: ");
            String addressInput = scanner.nextLine();
            
            System.out.print("Ingatlan irányítószáma: ");
            String zipInput = scanner.nextLine();
            
            Property property = new Property();
            property.city = cityInput;
            property.address = addressInput;
            
            // Hibakezelés
            try {
                property.zipCode = Integer.parseInt(zipInput);
            } catch (NumberFormatException e) {
                System.err.println("Hibás adat! Az irányítószámnak számnak kell lennie.");
                return; 
            }
            
            System.out.println(property.city + " " + property.address + " " + property.zipCode);
            
            FileManager.writeToFile(property.city + ":" + property.address + ":" + property.zipCode);
        }
    }   
}