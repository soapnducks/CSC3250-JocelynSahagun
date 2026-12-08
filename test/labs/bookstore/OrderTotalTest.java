package labs.bookstore;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class OrderTotalTest {
    @Test
    void wrappedCampusKitUsesStudentPriceOnce() {
        KitStore store = new CampusKitStore();
        PricingPolicy student = new StudentPrice();

        int actual = store.orderTotal(student, true);

        assertEquals(4500, actual);
    }

    @Test
    void unwrappedCampusKitUsesStudentPriceOnce() {
        KitStore store = new CampusKitStore();
        PricingPolicy student = new StudentPrice();

        int actual = store.orderTotal(student, false);

        assertEquals(4320, actual);
    }
}
