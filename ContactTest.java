import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class ContactTest {

    @Test
    public void testContactCreated() {
        Contact contact = new Contact("1", "John", "Smith", "6035551234", "12 Elm Street");
        assertEquals("1", contact.getContactId());
        assertEquals("John", contact.getFirstName());
        assertEquals("Smith", contact.getLastName());
        assertEquals("6035551234", contact.getPhone());
        assertEquals("12 Elm Street", contact.getAddress());
    }

    // 10 chars for id and names and 30 chars for address should still work
    @Test
    public void testMaxLength() {
        Contact contact = new Contact("0123456789", "Christophe", "Williamson", "6035551234", "123456789012345678901234567890");
        assertEquals("0123456789", contact.getContactId());
        assertEquals("Christophe", contact.getFirstName());
        assertEquals("Williamson", contact.getLastName());
        assertEquals("123456789012345678901234567890", contact.getAddress());
    }

    @Test
    public void testIdTooLong() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345678901", "John", "Smith", "6035551234", "12 Elm Street");
        });
    }

    @Test
    public void testIdNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact(null, "John", "Smith", "6035551234", "12 Elm Street");
        });
    }

    @Test
    public void testFirstNameInvalid() {
        // too long
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("1", "Christopher", "Smith", "6035551234", "12 Elm Street");
        });
        // null
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("1", null, "Smith", "6035551234", "12 Elm Street");
        });
    }

    @Test
    public void testLastNameInvalid() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("1", "John", "Rockefeller", "6035551234", "12 Elm Street");
        });
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("1", "John", null, "6035551234", "12 Elm Street");
        });
    }

    @Test
    public void testPhoneInvalid() {
        // less than 10 digits
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("1", "John", "Smith", "603555123", "12 Elm Street");
        });
        // more than 10 digits
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("1", "John", "Smith", "60355512345", "12 Elm Street");
        });
        // letters in phone
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("1", "John", "Smith", "603555abcd", "12 Elm Street");
        });
        // null
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("1", "John", "Smith", null, "12 Elm Street");
        });
    }

    @Test
    public void testAddressInvalid() {
        // 31 characters
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("1", "John", "Smith", "6035551234", "1234567890123456789012345678901");
        });
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("1", "John", "Smith", "6035551234", null);
        });
    }

    @Test
    public void testSetters() {
        Contact contact = new Contact("1", "John", "Smith", "6035551234", "12 Elm Street");
        contact.setFirstName("Jane");
        contact.setLastName("Doe");
        contact.setPhone("6035559876");
        contact.setAddress("45 Oak Avenue");

        assertEquals("Jane", contact.getFirstName());
        assertEquals("Doe", contact.getLastName());
        assertEquals("6035559876", contact.getPhone());
        assertEquals("45 Oak Avenue", contact.getAddress());
        // there is no setId method so id is still same
        assertEquals("1", contact.getContactId());
    }

    @Test
    public void testSettersInvalid() {
        Contact contact = new Contact("1", "John", "Smith", "6035551234", "12 Elm Street");
        assertThrows(IllegalArgumentException.class, () -> contact.setFirstName(null));
        assertThrows(IllegalArgumentException.class, () -> contact.setFirstName("Christopher"));
        assertThrows(IllegalArgumentException.class, () -> contact.setLastName(null));
        assertThrows(IllegalArgumentException.class, () -> contact.setLastName("Rockefeller"));
        assertThrows(IllegalArgumentException.class, () -> contact.setPhone("12345"));
        assertThrows(IllegalArgumentException.class, () -> contact.setPhone(null));
        assertThrows(IllegalArgumentException.class, () -> contact.setAddress(null));
    }
}
