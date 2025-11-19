// File: src/com/tripplanner/utils/InputValidator.java
package com.tripplanner.utils;

import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class InputValidator {
    public static boolean isValidEmail(String email) {
        return email != null && email.matches("^[A-Za-z0-9+_.-]+@(.+)$");
    }
    public static boolean isValidDate(String d) {
        try {
            DateTimeFormatter.ISO_LOCAL_DATE.parse(d);
            return true;
        } catch (DateTimeParseException e) { return false; }
    }
}