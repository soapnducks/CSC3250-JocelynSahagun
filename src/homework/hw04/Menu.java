package homework.hw04;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/** Composite containing leaf items, other menus, or any MenuComponent. */
public final class Menu implements MenuComponent, Iterable<MenuComponent> {
    private final String name;
    private final List<MenuComponent> children = new ArrayList<>();

    // Supplied constructor, fields, and name getter. Keep them unchanged.
    public Menu(String name) {
        this.name = Objects.requireNonNull(name, "name");
    }

    @Override
    public String getName() { return name; }

    /** Append in insertion order, retaining the supplied reference. */
    public void add(MenuComponent component) {
        Objects.requireNonNull(component, "component");
        children.add(component);
    }

    @Override
    public int getItemCount() {
        int total = 0;
        for (MenuComponent child : children) {
            total += child.getItemCount();
        }
        return total;
    }

    @Override
    public int getVegetarianCount() {
        int total = 0;
        for (MenuComponent child : children) {
            total += child.getVegetarianCount();
        }
        return total;
    }

    /** Iterate over immediate children only, with a fresh independent cursor. */
    @Override
    public Iterator<MenuComponent> iterator() {
        return new MenuIterator(children);
    }
}