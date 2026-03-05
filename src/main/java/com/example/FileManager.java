/*
* File: Fem.java
* Author: Sallai András
* Copyright: 2026, Sallai András
* Group: szit.hu
* Date: 2026-03-03
* Github: https://github.com/oktatrefakt/
* Licenc: MIT
* ---------------------------------------
* File: FileManager.java
* Refaktorálta: Traxler Koppány
* Csoport: II-N
* Dátum: 2026-03-05
*/

package com.example;

import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class FileManager {
    public static void writeToFile(String data) {
        try (FileWriter writer = new FileWriter("adat.txt", StandardCharsets.UTF_8, true)) {
            writer.write(data + "\n");
        } catch (IOException e) {
            System.err.println("Hiba a fájlba íráskor: " + e.getMessage());
        }
    }
}