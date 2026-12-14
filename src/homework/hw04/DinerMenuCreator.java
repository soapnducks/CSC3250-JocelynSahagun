package homework.hw04;

import java.util.Objects;

/** Concrete creator that chooses this dining location's products. */
public final class DinerMenuCreator extends MenuCreator {
    @Override
    public MenuItem createItem(String code) {
        Objects.requireNonNull(code, "code");
        switch (code) {
            case "drink":
                return new Tea();
            case "main":
                return new ChickenSandwich();
            default:
                throw new IllegalArgumentException("Unknown code: " + code);
        }
    }
}