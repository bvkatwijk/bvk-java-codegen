package nl.bvkatwijk.codegen;

import java.util.regex.Pattern;

public class Name {
    static String capitalize(String string) {
        return Pattern.compile("^.")
            .matcher(string)
            .replaceFirst(m -> m.group().toUpperCase());
    }

    public static String uncapitalize(String string) {
        return Pattern.compile("^.")
            .matcher(string)
            .replaceFirst(m -> m.group().toLowerCase());
    }

    public static String convertCamelCaseToSnakeRegex(String input) {
        return input
            .replaceAll("([A-Z])(?=[A-Z])", "$1_")
            .replaceAll("([a-z])([A-Z])", "$1_$2")
            .toLowerCase();
    }
}
