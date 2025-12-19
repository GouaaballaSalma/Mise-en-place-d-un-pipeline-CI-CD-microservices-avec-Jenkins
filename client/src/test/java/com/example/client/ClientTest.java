package com.example.client;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ClientTest {

    @Test
    void testClientCreation() {
        Client client = new Client(1L, "Jean Dupont", "jean@example.com", "0612345678");

        assertEquals(1L, client.getId());
        assertEquals("Jean Dupont", client.getName());
        assertEquals("jean@example.com", client.getEmail());
        assertEquals("0612345678", client.getPhone());
    }

    @Test
    void testClientSetters() {
        Client client = new Client();

        client.setId(2L);
        client.setName("Marie Martin");
        client.setEmail("marie@example.com");
        client.setPhone("0698765432");

        assertEquals(2L, client.getId());
        assertEquals("Marie Martin", client.getName());
        assertEquals("marie@example.com", client.getEmail());
        assertEquals("0698765432", client.getPhone());
    }

    @Test
    void testDefaultConstructor() {
        Client client = new Client();
        assertNull(client.getId());
        assertNull(client.getName());
    }
}
