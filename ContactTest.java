package contactservice;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class ContactTest {

    @Test
    void constructorStoresValidFields() {
        Contact c = new Contact("c1", "John", "Smith", "1234567890", "123 Main St");
        assertEquals("c1", c.getContactId());
        assertEquals("John", c.getFirstName());
        assertEquals("Smith", c.getLastName());
        assertEquals("1234567890", c.getPhone());
        assertEquals("123 Main St", c.getAddress());
    }

    @Test
    void idNullOrTooLongThrows() {
        assertThrows(IllegalArgumentException.class, () ->
                new Contact(null, "John", "Smith", "1234567890", "123 Main St"));
        assertThrows(IllegalArgumentException.class, () ->
                new Contact("12345678901", "John", "Smith", "1234567890", "123 Main St"));
    }

    @Test
    void firstNameNullOrTooLongThrows() {
        assertThrows(IllegalArgumentException.class, () ->
                new Contact("c1", null, "Smith", "1234567890", "123 Main St"));
        assertThrows(IllegalArgumentException.class, () ->
                new Contact("c1", "12345678901", "Smith", "1234567890", "123 Main St"));
    }

    @Test
    void lastNameNullOrTooLongThrows() {
        assertThrows(IllegalArgumentException.class, () ->
                new Contact("c1", "John", null, "1234567890", "123 Main St"));
        assertThrows(IllegalArgumentException.class, () ->
                new Contact("c1", "John", "12345678901", "1234567890", "123 Main St"));
    }

    @Test
    void phoneMustBeExactlyTenDigits() {
        assertThrows(IllegalArgumentException.class, () ->
                new Contact("c1", "John", "Smith", null, "123 Main St"));
        assertThrows(IllegalArgumentException.class, () ->
                new Contact("c1", "John", "Smith", "123", "123 Main St"));
        assertThrows(IllegalArgumentException.class, () ->
                new Contact("c1", "John", "Smith", "123456789A", "123 Main St"));
    }

    @Test
    void addressNullOrTooLongThrows() {
        assertThrows(IllegalArgumentException.class, () ->
                new Contact("c1", "John", "Smith", "1234567890", null));
        assertThrows(IllegalArgumentException.class, () ->
                new Contact("c1", "John", "Smith", "1234567890", "1234567890123456789012345678901"));
    }
    
}