package za.ac.cput.service;

import za.ac.cput.domain.ShoppingCart;

import java.util.List;

public interface IShoppingCartService extends IService<ShoppingCart, Long> {
    List<ShoppingCart> getAll();
}