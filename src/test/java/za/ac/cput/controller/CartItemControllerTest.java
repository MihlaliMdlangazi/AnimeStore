package za.ac.cput.controller;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import za.ac.cput.domain.CartItem;
import za.ac.cput.factory.CartItemFactory;
import za.ac.cput.service.ICartItemService;

import java.util.Arrays;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(CartItemController.class)
class CartItemControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ICartItemService cartItemService;

    private CartItem testItem;

    @BeforeEach
    void setUp() {
        testItem = CartItemFactory.buildCartItem(1L, "prod123", 2, 99.99);
    }

    @Test
    void testCreateCartItem() throws Exception {
        when(cartItemService.create(any(CartItem.class))).thenReturn(testItem);

        mockMvc.perform(post("/cartitem/create")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"cartItemId\":" + testItem.getCartItemId() + ",\"productId\":\"prod123\",\"quantity\":2,\"lineTotal\":199.98}"))
                .andExpect(status().isOk());
    }

    @Test
    void testReadCartItem() throws Exception {
        when(cartItemService.read(testItem.getCartItemId())).thenReturn(testItem);

        mockMvc.perform(get("/cartitem/read/{cartItemId}", testItem.getCartItemId()))
                .andExpect(status().isOk());
    }

    @Test
    void testUpdateCartItem() throws Exception {
        CartItem updatedItem = CartItemFactory.updateQuantity(testItem, 5, 99.99);
        when(cartItemService.update(any(CartItem.class))).thenReturn(updatedItem);

        mockMvc.perform(put("/cartitem/update")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"cartItemId\":" + testItem.getCartItemId() + ",\"productId\":\"prod123\",\"quantity\":5,\"lineTotal\":499.95}"))
                .andExpect(status().isOk());
    }

    @Test
    void testDeleteCartItem() throws Exception {
        when(cartItemService.delete(testItem.getCartItemId())).thenReturn(true);

        mockMvc.perform(delete("/cartitem/delete/{cartItemId}", testItem.getCartItemId()))
                .andExpect(status().isOk());
    }

    @Test
    void testGetAllCartItems() throws Exception {
        when(cartItemService.getAll()).thenReturn(Arrays.asList(testItem));

        mockMvc.perform(get("/cartitem/getall"))
                .andExpect(status().isOk());
    }
}