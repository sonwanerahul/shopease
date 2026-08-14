package com.rahul.shopease.Controller;

import com.rahul.shopease.DTO.Response.WishlistResponse;
import com.rahul.shopease.Entity.Customer;
import com.rahul.shopease.Entity.Wishlist;
import com.rahul.shopease.Service.WishlistService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/wishlist")
public class WishlistController {

    @Autowired
    WishlistService wishlistService;

    @PreAuthorize("hasRole('CUSTOMER')")
    @PostMapping("/add/{productId}")
    public WishlistResponse addWishlist(@PathVariable int productId, Authentication authencation){
        Customer customer = (Customer) authencation.getPrincipal();
        return wishlistService.addWishlist(customer.getCustomerId(),  productId);

    }

    @PreAuthorize("hasRole('CUSTOMER')")
    @GetMapping("/mywishlist")
    public List<WishlistResponse> getWishlist(Authentication authencation){
        Customer customer = (Customer) authencation.getPrincipal();
        return wishlistService.getMyWishlist(customer.getCustomerId());
    }

    @PreAuthorize("hasRole('CUSTOMER')")
    @DeleteMapping("delete/{productId}")
    public String deleteWishlist(@PathVariable int productId, Authentication authencation){
        Customer customer = (Customer) authencation.getPrincipal();
       return  wishlistService.deleteWishlist(customer.getCustomerId(),productId);
    }
}
