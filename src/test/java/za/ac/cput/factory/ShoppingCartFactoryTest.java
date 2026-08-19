package za.ac.cput.factory;

import org.junit.jupiter.api.Test;
import za.ac.cput.domain.ShoppingCart;

import static org.junit.jupiter.api.Assertions.*;

public class ShoppingCartFactoryTest {

    @Test
    void createShoppingCart_shouldReturnValidCart_whenUserIdIsValid() {
        ShoppingCart cart = ShoppingCartFactory.createShoppingCart("USER-001");

        assertNotNull(cart);
        assertNull(cart.getCartId());
        assertEquals("USER-001", cart.getUserId());
        assertNotNull(cart.getItems());
        assertTrue(cart.getItems().isEmpty());
        assertEquals(0.0, cart.getTotalAmount());
        assertEquals("ACTIVE", cart.getStatus());
    }

    @Test
    void createShoppingCart_withFullParameters_shouldReturnValidCart() {
        ShoppingCart cart = ShoppingCartFactory.createShoppingCart(1L, "USER-001", 100.0, "ACTIVE");

        assertNotNull(cart);
        assertEquals(1L, cart.getCartId());
        assertEquals("USER-001", cart.getUserId());
        assertEquals(100.0, cart.getTotalAmount());
        assertEquals("ACTIVE", cart.getStatus());
    }

    @Test
    void createShoppingCart_shouldThrowException_whenUserIdIsNull() {
        assertThrows(IllegalArgumentException.class, () -> ShoppingCartFactory.createShoppingCart(null));
    }

    @Test
    void createShoppingCart_shouldThrowException_whenUserIdIsEmpty() {
        assertThrows(IllegalArgumentException.class, () -> ShoppingCartFactory.createShoppingCart(""));
    }

    @Test
    void createShoppingCartWithStatus_shouldReturnCartWithGivenStatus() {
        ShoppingCart cart = ShoppingCartFactory.createShoppingCartWithStatus("USER-001", "PENDING");

        assertNotNull(cart);
        assertEquals("PENDING", cart.getStatus());
    }
}