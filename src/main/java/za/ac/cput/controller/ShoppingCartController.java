package za.ac.cput.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import za.ac.cput.domain.ShoppingCart;
import za.ac.cput.service.IShoppingCartService;

import java.util.List;

@RestController
@RequestMapping("/shoppingcart")
public class ShoppingCartController {

    private final IShoppingCartService shoppingCartService;

    @Autowired
    public ShoppingCartController(IShoppingCartService shoppingCartService) {
        this.shoppingCartService = shoppingCartService;
    }

    @PostMapping("/create")
    public ShoppingCart create(@RequestBody ShoppingCart shoppingCart) {
        return shoppingCartService.create(shoppingCart);
    }

    @GetMapping("/read/{cartId}")
    public ShoppingCart read(@PathVariable("cartId") Long cartId) {
        return shoppingCartService.read(cartId);
    }

    @PutMapping("/update")
    public ShoppingCart update(@RequestBody ShoppingCart shoppingCart) {
        return shoppingCartService.update(shoppingCart);
    }

    @DeleteMapping("/delete/{cartId}")
    public boolean delete(@PathVariable("cartId") Long cartId) {
        return shoppingCartService.delete(cartId);
    }

    @GetMapping("/getall")
    public List<ShoppingCart> getAll() {
        return shoppingCartService.getAll();
    }
}
