package ui;

import java.util.regex.Pattern;

public class InputValidator {

    // Email regex pattern
    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");

    // Phone pattern (10 digits)
    private static final Pattern PHONE_PATTERN =
            Pattern.compile("^\\d{10}$");

    // Validate Email
    public static boolean isValidEmail(String email) {
        if (email == null || email.isBlank()) {
            return false;
        }
        return EMAIL_PATTERN.matcher(email).matches();
    }

    // Validate Age
    public static boolean isValidAge(int age) {
        return age >= 16 && age <= 60;
    }

    // Validate Phone
    public static boolean isValidPhone(String phone) {
        if (phone == null || phone.isBlank()) {
            return false;
        }
        return PHONE_PATTERN.matcher(phone).matches();
    }

    // Validate Name
    public static boolean isValidName(String name) {
        return name != null && name.matches("[A-Za-z ]{2,50}");
    }
}
