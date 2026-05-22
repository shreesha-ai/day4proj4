package com.day4proj2.util;

import java.io.FileWriter;
import java.io.IOException;

public class LoggerUtil {

    public static void logError(String message) {

        try {
            FileWriter writer = new FileWriter("error.log", true);

            writer.write(message + "\n");

            writer.close();

        } catch (IOException e) {
            System.out.println("Error while logging.");
        }
    }
}