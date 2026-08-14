package com.rahul.shopease.Service;

import com.rahul.shopease.DTO.Response.WishlistResponse;
import com.rahul.shopease.Entity.Customer;
import com.rahul.shopease.Entity.Product;
import com.rahul.shopease.Entity.Wishlist;
import com.rahul.shopease.Exception.CustomerNotFoundException;
import com.rahul.shopease.Exception.ProductAlreadyInWishlistException;
import com.rahul.shopease.Exception.ProductNotFoundException;
import com.rahul.shopease.Repository.CustomerRepository;
import com.rahul.shopease.Repository.ProductRepository;
import com.rahul.shopease.Repository.WishlistRepository;
import com.rahul.shopease.Transformer.WishlistTransformer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WishlistService {
    @Autowired
    WishlistRepository wishlistRepository;
    @Autowired
    ProductRepository productRepository;
    @Autowired
    CustomerRepository customerRepository;

    // ADD WISHLIST
    public WishlistResponse addWishlist(int customerId, int productId) {
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new CustomerNotFoundException("Customer not found"));

        Product product = productRepository.findById(productId)
                .orElseThrow(()-> new ProductNotFoundException("Product not found"));

        if(wishlistRepository.existsByCustomerCustomerIdAndProductProductId(customerId, productId)) {
            throw new ProductAlreadyInWishlistException("Wishlist already exists");
        }

        Wishlist wishlist = new Wishlist();
        wishlist.setCustomer(customer);
        wishlist.setProduct(product);

        Wishlist savedWishlist = wishlistRepository.save(wishlist);

        return WishlistTransformer.wishlistToWishlistResponse(savedWishlist);

    }

    //GET MY WISHLIST
    public List<WishlistResponse> getMyWishlist(int customerId) {
        List<Wishlist> wishlists = wishlistRepository.findByCustomerCustomerId(customerId);
        return wishlists.stream().map(WishlistTransformer::wishlistToWishlistResponse)
                .toList();
    }

    //Product Remove from wishlist
    public String deleteWishlist(int customerId, int productId) {
        Wishlist wishlist = wishlistRepository.findWishList(customerId,productId)
                .orElseThrow(() -> new ProductNotFoundException("Wishlist item not found"));

        wishlistRepository.delete(wishlist);
        return "Prodcut removerd from Wishlist";

    }
}
