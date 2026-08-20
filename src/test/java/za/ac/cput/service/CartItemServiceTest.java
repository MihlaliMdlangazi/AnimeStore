package za.ac.cput.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import za.ac.cput.domain.CartItem;
import za.ac.cput.factory.CartItemFactory;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class CartItemServiceTest {

    @Autowired
    private ICartItemService cartItemService;

    private CartItem testItem;

    @BeforeEach
    void setUp() {
        testItem = CartItemFactory.createCartItem("PROD-001", 2, 29.99);
    }

    @Test
    void testCreate() {
        CartItem created = cartItemService.create(testItem);
        assertNotNull(created);
        assertNotNull(created.getCartItemId());
        assertEquals("PROD-001", created.getProductId());
    }

    @Test
    void testRead() {
        CartItem created = cartItemService.create(testItem);
        CartItem read = cartItemService.read(created.getCartItemId());
        assertNotNull(read);
        assertEquals(created.getCartItemId(), read.getCartItemId());
    }

    @Test
    void testUpdate() {
        CartItem created = cartItemService.create(testItem);
        CartItem updatedToSave = CartItemFactory.updateQuantity(created, 5, 29.99);
        CartItem updated = cartItemService.update(updatedToSave);

        assertNotNull(updated);
        assertEquals(5, updated.getQuantity());
        assertEquals(149.95, updated.getLineTotal());
    }

    @Test
    void testDelete() {
        CartItem created = cartItemService.create(testItem);
        Long id = created.getCartItemId();
        boolean success = cartItemService.delete(id);

        assertTrue(success);
        assertNull(cartItemService.read(id));
    }

    @Test
    void testGetAll() {
        cartItemService.create(testItem);
        List<CartItem> list = cartItemService.getAll();
        assertNotNull(list);
        assertFalse(list.isEmpty());
    }
}