package org.example.java_web_service_session10_bai1.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.java_web_service_session10_bai1.dto.AddCartItemRequest;
import org.example.java_web_service_session10_bai1.entity.CartItem;
import org.example.java_web_service_session10_bai1.repository.CartItemRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class CartService {

    private final CartItemRepository cartItemRepository;

    public CartItem addToCart(AddCartItemRequest request) {

        log.info(
                "Thêm vào giỏ hàng. userId={}, productId={}, số lượng ={}",
                request.getUserId(),
                request.getProductId(),
                request.getQuantity()
        );

        if (request.getProductId().trim().isEmpty()) {

            log.warn("Id sản phẩm không hợp lệ từ user={}", request.getUserId());

            throw new RuntimeException("Id sản phẩm không được để trống");
        }

        if (request.getQuantity() <= 0) {

            log.warn(
                    "Số lượng không hợp lệ ={} từ user={}",
                    request.getQuantity(),
                    request.getUserId()
            );

            throw new RuntimeException("Số lượng phải lớn hơn 0");
        }

        CartItem cartItem = cartItemRepository
                .findByUserIdAndProductId(request.getUserId(), request.getProductId())
                .map(existingItem -> {

                    existingItem.setQuantity(existingItem.getQuantity() + request.getQuantity());

                    log.info(
                            "Cập nhập số lượng thành công. Id sản phẩm ={}, số lượng mới ={}",
                            existingItem.getProductId(),
                            existingItem.getQuantity()
                    );

                    return existingItem;

                })
                .orElseGet(() -> {

                    CartItem newItem =
                            CartItem.builder()
                                    .userId(request.getUserId())
                                    .productId(request.getProductId())
                                    .quantity(request.getQuantity())
                                    .build();

                    log.info(
                            "Tạo sản phẩm thành công. Id sản phẩm ={}, số lượng ={}",
                            newItem.getProductId(),
                            newItem.getQuantity()
                    );

                    return newItem;
                });

        CartItem savedItem = cartItemRepository.save(cartItem);

        log.info("Thêm vào giỏ hàng thành công. Id={}", savedItem.getId());

        return savedItem;
    }

    public List<CartItem> getCartByUserId(
            String userId
    ) {
        log.info("Tìm sản phẩm với userId={}", userId);

        return cartItemRepository.findByUserId(userId);
    }

    public List<CartItem> getAllCartItems() {

        return cartItemRepository.findAll();
    }

    public CartItem getById(Long id) {

        return cartItemRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy"));
    }

    public void deleteById(Long id) {

        log.info("Xóa sản phẩm với id={}", id);

        cartItemRepository.deleteById(id);
    }
}
