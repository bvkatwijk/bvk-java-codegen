package nl.bvkatwijk.codegen;

import io.vavr.collection.List;

import java.util.function.Predicate;

public record Pack(List<String> dirs) {
    public static Pack of(String packDir) {
        return new Pack(List.of(packDir.split("[/.]")).filter(Predicate.not(String::isBlank)));
    }

    public String format() {
        return dirs.mkString(".");
    }
}
