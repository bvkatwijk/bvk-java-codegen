package nl.bvkatwijk.codegen;

import io.vavr.control.Option;

public record Type(Option<String> pack, String name) {
    public static Type qualify(String qualified) {
        return qualified.contains(".")
            ? new Type(Option.of(qualified.substring(0, qualified.lastIndexOf("."))), qualified.substring(qualified.lastIndexOf(".") + 1))
            : new Type(Option.none(), qualified);
    }

    public String single() {
        return name().substring(0, 1).toLowerCase() + name().substring(1);
    }

    public String plural() {
        return single() + "s";
    }

    public String constant() {
        return name.toUpperCase();
    }

    public String qualified() {
        return pack.fold(() -> name, p -> p + "." + name);
    }

    public String importStatement() {
        return "import " + qualified() + ";";
    }
}
