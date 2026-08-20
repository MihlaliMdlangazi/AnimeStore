package za.ac.cput.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import za.ac.cput.domain.ShoppingCart;
import za.ac.cput.factory.ShoppingCartFactory;
import za.ac.cput.service.IShoppingCartService;

import java.util.Collections;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ShoppingCartController.class)
class ShoppingCartControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private IShoppingCartService shoppingCartService;

    private ShoppingCart testCart;

    @BeforeEach
    void setUp() {
        testCart = ShoppingCartFactory.createShoppingCart(1L, "USER-001", 199.98, "ACTIVE");
    }

    @Test
    void testCreateShoppingCart() throws Exception {
        when(shoppingCartService.create(any(ShoppingCart.class))).thenReturn(testCart);

        mockMvc.perform(post("/shoppingcart/create")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(testCart)))
                .andExpect(status().isOk());
    }

    @Test
    void testReadShoppingCart() throws Exception {
        when(shoppingCartService.read(testCart.getCartId())).thenReturn(testCart);

        mockMvc.perform(get("/shoppingcart/read/{cartId}", testCart.getCartId()))
                .andExpect(status().isOk());
    }

    @Test
    void testUpdateShoppingCart() throws Exception {
        ShoppingCart updatedCart = ShoppingCartFactory.createShoppingCart(1L, "USER-001", 250.00, "ACTIVE");
        when(shoppingCartService.update(any(ShoppingCart.class))).thenReturn(updatedCart);

        mockMvc.perform(put("/shoppingcart/update")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updatedCart)))
                .andExpect(status().isOk());
    }

    @Test
    void testDeleteShoppingCart() throws Exception {
        when(shoppingCartService.delete(testCart.getCartId())).thenReturn(true);

        mockMvc.perform(delete("/shoppingcart/delete/{cartId}", testCart.getCartId()))
                .andExpect(status().isOk());
    }

    @Test
    void testGetAllShoppingCarts() throws Exception {
        when(shoppingCartService.getAll()).thenReturn(Collections.singletonList(testCart));

        mockMvc.perform(get("/shoppingcart/getall"))
                .andExpect(status().isOk());
    }
}