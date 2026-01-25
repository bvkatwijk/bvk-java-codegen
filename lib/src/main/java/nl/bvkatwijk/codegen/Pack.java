package nl.bvkatwijk.codegen;

import io.vavr.collection.List;

public record Pack(List<String> dirs) {
    public static Pack of(String packDir) {
        return new Pack(List.of(packDir.split("[/\\.]")));
    }

    public String format() {
        return dirs.mkString(".");
    }
}
