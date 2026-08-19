package com.ecommerce.order.services;

import com.ecommerce.order.clients.ProductServiceClient;
import com.ecommerce.order.clients.UserServiceClient;
import com.ecommerce.order.dto.CartItemRequest;
import com.ecommerce.order.dto.ProductResponse;
import com.ecommerce.order.dto.UserResponse;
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
    private final ProductServiceClient productServiceClient;
    private final UserServiceClient userServiceClient;
//    private final UserRepository userRepository;

    public boolean addToCart(String userId, CartItemRequest request) {
        ProductResponse productResponse =productServiceClient.getProductDetails(request.getProductId());
        if(productResponse==null)return false;
//

        if(productResponse.getStockQuantity()<request.getQuantity())
            return false;
//
        UserResponse userResponse=userServiceClient.getUserDetails(userId);
        if(userResponse==null)return false;


        CartItem existingCartItem=cartItemRepository.findByUserIdAndProductId(userId, String.valueOf(request.getProductId()));
        if(existingCartItem!=null){
            existingCartItem.setQuantity(existingCartItem.getQuantity()+request.getQuantity());
            existingCartItem.setPrice(BigDecimal.valueOf(1000));
            cartItemRepository.save(existingCartItem);
        }
        else{
            CartItem cartItem=new CartItem();
            cartItem.setQuantity(request.getQuantity());
            cartItem.setProductId(String.valueOf(request.getProductId()));
            cartItem.setUserId(userId);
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
