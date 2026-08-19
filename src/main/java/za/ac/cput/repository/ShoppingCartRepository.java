package za.ac.cput.repository;

import za.ac.cput.domain.ShoppingCart;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ShoppingCartRepository implements IRepository<ShoppingCart, Long> {
    private static ShoppingCartRepository repository = null;
    private List<ShoppingCart> cartList;

    private ShoppingCartRepository() {
        cartList = new ArrayList<>();
    }

    public static ShoppingCartRepository getInstance() {
        if (repository == null) {
            repository = new ShoppingCartRepository();
        }
        return repository;
    }

    public void clear() {
        cartList.clear();
    }

    @Override
    public ShoppingCart create(ShoppingCart cart) {
        if (cart == null) {
            throw new IllegalArgumentException("ShoppingCart cannot be null");
        }
        cartList.add(cart);
        return cart;
    }

    @Override
    public Optional<ShoppingCart> read(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("ID cannot be null");
        }
        for (ShoppingCart cart : cartList) {
            if (cart.getCartId().equals(id)) {
                return Optional.of(cart);
            }
        }
        return Optional.empty();
    }

    @Override
    public ShoppingCart update(ShoppingCart cart) {
        Optional<ShoppingCart> oldCart = read(cart.getCartId());
        if (oldCart.isPresent()) {
            cartList.remove(oldCart.get());
            cartList.add(cart);
            return cart;
        }
        throw new IllegalStateException("ShoppingCart not found with id: " + cart.getCartId());
    }

    @Override
    public boolean delete(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("ID cannot be null");
        }
        Optional<ShoppingCart> cartToDelete = read(id);
        if (cartToDelete.isPresent()) {
            return cartList.remove(cartToDelete.get());
        }
        return false;
    }

    @Override
    public List<ShoppingCart> getAll() {
        return cartList;
    }
}