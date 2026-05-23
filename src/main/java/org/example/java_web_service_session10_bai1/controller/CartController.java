package org.example.java_web_service_session10_bai1.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.java_web_service_session10_bai1.dto.AddCartItemRequest;
import org.example.java_web_service_session10_bai1.entity.CartItem;
import org.example.java_web_service_session10_bai1.service.CartService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
@Slf4j
public class CartController {

    private final CartService cartService;

    @PostMapping("/add")
    public CartItem addToCart(@Valid @RequestBody AddCartItemRequest request
    ) {

        log.info("API /api/cart/add called for userId={}", request.getUserId());

        return cartService.addToCart(request);
    }

    @GetMapping("/{userId}")
    public List<CartItem> getCart(@PathVariable String userId) {

        log.info("API /api/cart/{} called", userId);

        return cartService.getCartByUserId(userId);
    }

    @GetMapping
    public List<CartItem> getAll() {
        return cartService.getAllCartItems();
    }

    @GetMapping("/item/{id}")
    public CartItem getById(@PathVariable Long id) {
        return cartService.getById(id);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        cartService.deleteById(id);
    }
}
