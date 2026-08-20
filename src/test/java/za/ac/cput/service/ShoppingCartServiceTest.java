package za.ac.cput.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import za.ac.cput.domain.ShoppingCart;
import za.ac.cput.factory.ShoppingCartFactory;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class ShoppingCartServiceTest {

    @Autowired
    private IShoppingCartService shoppingCartService;

    private ShoppingCart testCart;

    @BeforeEach
    void setUp() {
        testCart = ShoppingCartFactory.createShoppingCart("USER-001");
    }

    @Test
    void testCreate() {
        ShoppingCart created = shoppingCartService.create(testCart);
        assertNotNull(created);
        assertNotNull(created.getCartId());
        assertEquals("USER-001", created.getUserId());
    }

    @Test
    void testRead() {
        ShoppingCart created = shoppingCartService.create(testCart);
        ShoppingCart read = shoppingCartService.read(created.getCartId());
        assertNotNull(read);
        assertEquals(created.getCartId(), read.getCartId());
    }

    @Test
    void testUpdate() {
        ShoppingCart created = shoppingCartService.create(testCart);
        ShoppingCart updatedCart = ShoppingCartFactory.createShoppingCart(
                created.getCartId(),
                created.getUserId(),
                250.00,
                "ACTIVE"
        );
        ShoppingCart updated = shoppingCartService.update(updatedCart);

        assertNotNull(updated);
        assertEquals(250.00, updated.getTotalAmount());
    }

    @Test
    void testDelete() {
        ShoppingCart created = shoppingCartService.create(testCart);
        Long id = created.getCartId();
        boolean success = shoppingCartService.delete(id);

        assertTrue(success);
        assertNull(shoppingCartService.read(id));
    }

    @Test
    void testGetAll() {
        shoppingCartService.create(testCart);
        List<ShoppingCart> list = shoppingCartService.getAll();
        assertNotNull(list);
        assertFalse(list.isEmpty());
    }
}