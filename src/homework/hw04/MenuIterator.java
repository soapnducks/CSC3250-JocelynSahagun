package homework.hw04;

import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Objects;

/** Traverses immediate children in insertion order using its own position. */
public final class MenuIterator implements Iterator<MenuComponent> {
    private final List<MenuComponent> elements;
    private int position = 0;

    // Supplied fields and constructor. The list is unchanged during traversal.
    public MenuIterator(List<MenuComponent> elements) {
        this.elements = Objects.requireNonNull(elements, "elements");
    }

    @Override
    public boolean hasNext() {
        return position < elements.size();
    }

    @Override
    public MenuComponent next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        return elements.get(position++);
    }

    // Iterator's default remove() remains unsupported.
}