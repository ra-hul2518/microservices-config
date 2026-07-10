package com.ecommerce.order.services;

import com.ecommerce.order.dto.CartItemRequest;
import com.ecommerce.order.models.CartItem;
//import com.ecommerce.order.models.Product;
//import com.app.ecom.model.User;
import com.ecommerce.order.repositories.CartItemRepository;
//import com.app.ecom.repository.ProductRepository;
//import com.app.ecom.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class CartService {
//    private final ProductRepository productRepository;
    private final CartItemRepository cartItemRepository;
//    private final UserRepository userRepository;

    public boolean addToCart(String userId, CartItemRequest request) {
//        Optional<Product> productOpt=productRepository.findById(request.getProductId());
//        if(productOpt.isEmpty())return false;
//
//        Product product=productOpt.get();
//        if(product.getStockQuantity()<request.getQuantity())
//            return false;
//
//        Optional<User>userOpt=userRepository.findById(Long.valueOf(userId));
//        if(userOpt.isEmpty())return false;
//        User user=userOpt.get();

        CartItem existingCartItem=cartItemRepository.findByUserIdAndProductId(userId, String.valueOf(request.getProductId()));
        if(existingCartItem!=null){
            existingCartItem.setQuantity(existingCartItem.getQuantity()+request.getQuantity());
            existingCartItem.setPrice(BigDecimal.valueOf(1000));
            cartItemRepository.save(existingCartItem);
        }
        else{
            CartItem cartItem=new CartItem();
            cartItem.setQuantity(request.getQuantity());
            cartItem.setProductId(request.getProductId());
            cartItem.setUserId(Long.valueOf(userId));
            cartItem.setPrice(BigDecimal.valueOf(1000));
            cartItemRepository.save(cartItem);


        }
        return true;



    }

    public boolean deleteItemFromCart(String userId, String productId) {


        CartItem cartItem = cartItemRepository.findByUserIdAndProductId(userId, productId);

        if (cartItem == null) {
            return false;
        }

        cartItemRepository.delete(cartItem);

        return true;



    }

    public List<CartItem> getCartForUser(String userId) {

    return cartItemRepository.findByUserId(userId);



    }

    public void clearCart(String userId) {


                cartItemRepository.deleteByUserId(userId);
    }

}
