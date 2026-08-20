package za.ac.cput.repository;

import org.springframework.stereotype.Repository;
import za.ac.cput.domain.CartItem;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class CartItemRepository implements IRepository<CartItem, Long> {
    private static CartItemRepository instance;
    private List<CartItem> cartItemList;

    private CartItemRepository() {
        cartItemList = new ArrayList<>();
    }

    public static CartItemRepository getInstance() {
        if (instance == null) {
            instance = new CartItemRepository();
        }
        return instance;
    }

    public void clear() {
        cartItemList.clear();
    }

    @Override
    public CartItem create(CartItem item) {
        if (item == null) {
            throw new IllegalArgumentException("CartItem cannot be null");
        }
        cartItemList.add(item);
        return item;
    }

    @Override
    public Optional<CartItem> read(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("ID cannot be null");
        }
        for (CartItem item : cartItemList) {
            if (item.getCartItemId().equals(id)) {
                return Optional.of(item);
            }
        }
        return Optional.empty();
    }

    @Override
    public CartItem update(CartItem item) {
        Optional<CartItem> oldItem = read(item.getCartItemId());
        if (oldItem.isPresent()) {
            cartItemList.remove(oldItem.get());
            cartItemList.add(item);
            return item;
        }
        throw new IllegalStateException("CartItem not found with id: " + item.getCartItemId());
    }

    @Override
    public boolean delete(Long id) {
        Optional<CartItem> itemToDelete = read(id);
        if (itemToDelete.isPresent()) {
            return cartItemList.remove(itemToDelete.get());
        }
        return false;
    }

    @Override
    public List<CartItem> getAll() {
        return cartItemList;
    }
}