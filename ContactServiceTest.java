import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ContactServiceTest {

    private ContactService service;

    @BeforeEach
    public void setUp() {
        service = new ContactService();
        Contact contact = new Contact("1", "John", "Smith", "6035551234", "12 Elm Street");
        service.addContact(contact);
    }

    @Test
    public void testAddContact() {
        Contact contact = new Contact("2", "Jane", "Doe", "6035559876", "45 Oak Avenue");
        service.addContact(contact);
        assertEquals(contact, service.getContact("2"));
    }

    @Test
    public void testAddDuplicateId() {
        // contact with id "1" is already added in setUp
        Contact contact = new Contact("1", "Jane", "Doe", "6035559876", "45 Oak Avenue");
        assertThrows(IllegalArgumentException.class, () -> {
            service.addContact(contact);
        });
    }

    @Test
    public void testDeleteContact() {
        service.deleteContact("1");
        // contact should not be found after delete
        assertThrows(IllegalArgumentException.class, () -> {
            service.getContact("1");
        });
    }

    @Test
    public void testDeleteWrongId() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.deleteContact("5");
        });
    }

    @Test
    public void testUpdateFields() {
        service.updateFirstName("1", "Jane");
        service.updateLastName("1", "Doe");
        service.updatePhone("1", "6035559876");
        service.updateAddress("1", "45 Oak Avenue");

        Contact contact = service.getContact("1");
        assertEquals("Jane", contact.getFirstName());
        assertEquals("Doe", contact.getLastName());
        assertEquals("6035559876", contact.getPhone());
        assertEquals("45 Oak Avenue", contact.getAddress());
    }

    @Test
    public void testUpdateInvalid() {
        // wrong id
        assertThrows(IllegalArgumentException.class, () -> {
            service.updateFirstName("5", "Jane");
        });
        // values are checked same as in Contact
        assertThrows(IllegalArgumentException.class, () -> {
            service.updateLastName("1", null);
        });
        assertThrows(IllegalArgumentException.class, () -> {
            service.updatePhone("1", "12345");
        });
    }
}
