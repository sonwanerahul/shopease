package com.rahul.shopease.Transformer;

import com.rahul.shopease.DTO.Response.WishlistResponse;
import com.rahul.shopease.Entity.Wishlist;

public class WishlistTransformer {

    public static WishlistResponse wishlistToWishlistResponse(Wishlist wishlist){
        return WishlistResponse.builder()
                .wishlistId(wishlist.getWishlistId())
                .customerId(wishlist.getCustomer().getCustomerId())
                .productId(wishlist.getProduct().getProductId())
                .prodcutName(wishlist.getProduct().getProductName())
                .build();
    }
}
