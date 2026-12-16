package nl.bvkatwijk.codegen;

import io.vavr.collection.Traversable;

import static nl.bvkatwijk.codegen.Defaults.LINE_BREAK;

public record Code() {
    public static String render(Traversable<String> code) {
        return code.mkString(LINE_BREAK);
    }
}
