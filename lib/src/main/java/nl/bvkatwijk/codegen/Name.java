package nl.bvkatwijk.codegen;

import java.util.regex.Pattern;

public class Name {
    static String capitalize(String string) {
        return Pattern.compile("^.")
            .matcher(string)
            .replaceFirst(m -> m.group().toUpperCase());
    }

    static String uncapitalize(String string) {
        return Pattern.compile("^.")
            .matcher(string)
            .replaceFirst(m -> m.group().toLowerCase());
    }
}
