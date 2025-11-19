// File: src/com/tripplanner/utils/FileUtils.java
package com.tripplanner.utils;

import java.io.FileWriter;
import java.io.PrintWriter;

public class FileUtils {
    public static void appendToFile(String path, String text) {
        try (PrintWriter out = new PrintWriter(new FileWriter(path, true))) {
            out.println(text);
        } catch (Exception e) { /* ignore */ }
    }
}