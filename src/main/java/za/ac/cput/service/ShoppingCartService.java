package za.ac.cput.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import za.ac.cput.domain.ShoppingCart;
import za.ac.cput.repository.ShoppingCartRepository;

import java.util.List;

@Service
public class ShoppingCartService implements IShoppingCartService {

    private final ShoppingCartRepository shoppingCartRepository;

    @Autowired
    public ShoppingCartService(ShoppingCartRepository shoppingCartRepository) {
        this.shoppingCartRepository = shoppingCartRepository;
    }

    @Override
    public ShoppingCart create(ShoppingCart shoppingCart) {
        return shoppingCartRepository.save(shoppingCart);
    }

    @Override
    public ShoppingCart read(Long id) {
        return shoppingCartRepository.findById(id).orElse(null);
    }

    @Override
    public ShoppingCart update(ShoppingCart shoppingCart) {
        if (!shoppingCartRepository.existsById(shoppingCart.getCartId())) {
            throw new IllegalStateException("ShoppingCart not found");
        }
        return shoppingCartRepository.save(shoppingCart);
    }

    @Override
    public boolean delete(Long id) {
        if (!shoppingCartRepository.existsById(id)) {
            return false;
        }
        shoppingCartRepository.deleteById(id);
        return true;
    }

    @Override
    public List<ShoppingCart> getAll() {
        return shoppingCartRepository.findAll();
    }
}