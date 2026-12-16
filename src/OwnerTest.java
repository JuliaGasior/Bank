//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class OwnerTest {
    public OwnerTest() {
    }

    @Test
    void testCreation() {
        Owner o = new Owner("name", "street", "00-000", "city");
        Assertions.assertEquals("name", o.getName());
    }

    @Test
    void testInvalidName() {
        Owner o = new Owner("name", "street", "00-000", "city");
        Assertions.assertThrows(IllegalArgumentException.class, () -> o.setName("a"));
    }

    @Test
    void testInvalidPostalCode() {
        Owner o = new Owner("name", "street", "00-000", "city");
        Assertions.assertThrows(IllegalArgumentException.class, () -> o.setPostalCode("11-222a"));
    }

    @Test
    void testValidPostalCode() {
        Owner o = new Owner("name", "street", "00-000", "city");
        o.setPostalCode("11-111");
        Assertions.assertEquals("11-111", o.getPostalCode());
    }
}