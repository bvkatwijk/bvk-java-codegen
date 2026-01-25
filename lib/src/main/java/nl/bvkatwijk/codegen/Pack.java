package nl.bvkatwijk.codegen;

import io.vavr.collection.List;

public record Pack(List<String> dirs) {
    public String format() {
        return dirs.mkString(".");
    }
}
