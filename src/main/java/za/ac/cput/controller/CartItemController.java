package za.ac.cput.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import za.ac.cput.domain.CartItem;
import za.ac.cput.service.ICartItemService;

import java.util.List;

@RestController
@RequestMapping("/cartitem")
public class CartItemController {

    private final ICartItemService cartItemService;

    @Autowired
    public CartItemController(ICartItemService cartItemService) {
        this.cartItemService = cartItemService;
    }

    @PostMapping("/create")
    public CartItem create(@RequestBody CartItem cartItem) {
        return cartItemService.create(cartItem);
    }

    @GetMapping("/read/{cartItemId}")
    public CartItem read(@PathVariable("cartItemId") Long cartItemId) {
        return cartItemService.read(cartItemId);
    }

    @PutMapping("/update")
    public CartItem update(@RequestBody CartItem cartItem) {
        return cartItemService.update(cartItem);
    }

    @DeleteMapping("/delete/{cartItemId}")
    public boolean delete(@PathVariable("cartItemId") Long cartItemId) {
        return cartItemService.delete(cartItemId);
    }

    @GetMapping("/getall")
    public List<CartItem> getAll() {
        return cartItemService.getAll();
    }
}
