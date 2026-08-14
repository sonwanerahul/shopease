package com.rahul.shopease.Repository;

import com.rahul.shopease.Entity.Wishlist;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface WishlistRepository extends JpaRepository<Wishlist, Integer> {

    boolean existsByCustomerCustomerIdAndProductProductId(int customerCustomerId, int productId);

    List<Wishlist> findByCustomerCustomerId(int customerId);

    @Query("SELECT w FROM Wishlist w " + "WHERE w. customer.customerId=:customerId "+"AND w.product.productId=:productId")
    Optional<Wishlist>findWishList(@Param("customerId") int  customerId, @Param("productId") int productId);

}
