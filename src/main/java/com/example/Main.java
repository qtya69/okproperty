/*
* File: Main.java
* Author: Sallai András
* Copyright: 2026, Sallai András
* Group: szit.hu
* Date: 2026-03-03
* Github: https://github.com/oktatrefakt/
* Licenc: MIT
* ---------------------------------------
* File: Main.java
* Refaktorálta: Traxler Koppány
* Csoport: II-N
* Dátum: 2026-03-05
*/

package com.example;

public class Main {
    /* A Main a főosztály. A főosztályban a fő 
    metódus a main() metódus, aminek az args egy kötelező
    paramétere. Más nyelvekben elhagyható, itt nem. */
    public static void main(String[] args) {
        System.out.println("Ingatlan tárolása...");
        PropertyInput input = new PropertyInput();
        input.readData();
    }
}