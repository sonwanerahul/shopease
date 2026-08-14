package com.rahul.shopease.DTO.Response;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class WishlistResponse {
    private int wishlistId;
    private int customerId;
    private int productId;
    private String prodcutName;
}
