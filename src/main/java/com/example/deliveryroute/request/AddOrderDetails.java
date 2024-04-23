package com.example.deliveryroute.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class AddOrderDetails {
    private Long restaurantId;
    private Long userId;

    private Long preparationTime;

    private Long amount;

    public boolean isValid() {
        if(this.restaurantId == null || this.restaurantId == 0) return false;
        if(this.userId == null || this.userId == 0) return false;
        if(this.preparationTime == null || this.preparationTime == 0) return false;
        return true;
    }
}
