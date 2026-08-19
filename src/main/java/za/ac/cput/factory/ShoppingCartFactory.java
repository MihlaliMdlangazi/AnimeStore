package za.ac.cput.factory;

import za.ac.cput.domain.ShoppingCart;

import java.util.ArrayList;

public class ShoppingCartFactory {

    private static final String DEFAULT_STATUS = "ACTIVE";

    public static ShoppingCart createShoppingCart(Long cartId, String userId, double totalAmount, String status) {
        if (userId == null || userId.trim().isEmpty()) {
            throw new IllegalArgumentException("User ID cannot be null or empty");
        }
        if (status == null || status.trim().isEmpty()) {
            throw new IllegalArgumentException("Status cannot be null or empty");
        }

        return new ShoppingCart.Builder()
                .setCartId(cartId)
                .setUserId(userId)
                .setItems(new ArrayList<>())
                .setTotalAmount(totalAmount)
                .setStatus(status)
                .build();
    }

    public static ShoppingCart createShoppingCart(String userId) {
        if (userId == null || userId.trim().isEmpty()) {
            throw new IllegalArgumentException("User ID cannot be null or empty");
        }

        return new ShoppingCart.Builder()
                .setCartId(null)
                .setUserId(userId)
                .setItems(new ArrayList<>())
                .setTotalAmount(0.0)
                .setStatus(DEFAULT_STATUS)
                .build();
    }

    public static ShoppingCart createShoppingCartWithStatus(String userId, String status) {
        if (userId == null || userId.trim().isEmpty()) {
            throw new IllegalArgumentException("User ID cannot be null or empty");
        }
        if (status == null || status.trim().isEmpty()) {
            throw new IllegalArgumentException("Status cannot be null or empty");
        }

        return new ShoppingCart.Builder()
                .setCartId(null)
                .setUserId(userId)
                .setItems(new ArrayList<>())
                .setTotalAmount(0.0)
                .setStatus(status)
                .build();
    }
}