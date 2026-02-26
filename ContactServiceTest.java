package contactservice;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class ContactServiceTest {

    @Test
    void addContactStoresAndGetReturnsIt() {
        ContactService service = new ContactService();
        Contact c = new Contact("c1", "John", "Smith", "1234567890", "123 Main St");
        service.addContact(c);

        Contact stored = service.getContact("c1");
        assertNotNull(stored);
        assertEquals("c1", stored.getContactId());
    }

    @Test
    void addDuplicateIdThrows() {
        ContactService service = new ContactService();
        service.addContact(new Contact("c1", "John", "Smith", "1234567890", "123 Main St"));

        assertThrows(IllegalArgumentException.class, () ->
                service.addContact(new Contact("c1", "Jane", "Doe", "0987654321", "456 Oak Ave")));
    }

    @Test
    void deleteRemovesAndMissingThrows() {
        ContactService service = new ContactService();
        service.addContact(new Contact("c1", "John", "Smith", "1234567890", "123 Main St"));

        service.deleteContact("c1");
        assertNull(service.getContact("c1"));

        assertThrows(IllegalArgumentException.class, () -> service.deleteContact("c1"));
    }

    @Test
    void updateFieldsPersist() {
        ContactService service = new ContactService();
        service.addContact(new Contact("c1", "John", "Smith", "1234567890", "123 Main St"));

        service.updateFirstName("c1", "Jane");
        service.updateLastName("c1", "Doe");
        service.updatePhone("c1", "0987654321");
        service.updateAddress("c1", "456 Oak Ave");

        Contact updated = service.getContact("c1");
        assertEquals("Jane", updated.getFirstName());
        assertEquals("Doe", updated.getLastName());
        assertEquals("0987654321", updated.getPhone());
        assertEquals("456 Oak Ave", updated.getAddress());
    }

    @Test
    void updateMissingIdThrows() {
        ContactService service = new ContactService();
        assertThrows(IllegalArgumentException.class, () -> service.updateFirstName("missing", "Jane"));
    }
}
