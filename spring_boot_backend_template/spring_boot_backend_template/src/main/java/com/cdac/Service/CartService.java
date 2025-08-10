package com.cdac.Service;

import com.cdac.Entity.Cart;

public interface CartService {
    Cart createCart(Cart cart);
    Cart getCartById(Long id);
    void deleteCart(Long id);
}
