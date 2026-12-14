package homework.hw04;

import java.util.Objects;

/** Concrete creator that chooses this dining location's products. */
public final class CafeMenuCreator extends MenuCreator {
    @Override
    public MenuItem createItem(String code) {
        Objects.requireNonNull(code, "code");
        switch (code) {
            case "drink": return new Coffee();
            case "main": return new VeggieSandwich();
            default: throw new IllegalArgumentException("Unknown code: " + code);
        }
    }
}