package com.example.deliveryroute.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "order_details")
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;
    private Long customerId;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "restaurantId", referencedColumnName = "entityId")
    private User restaurant;
    private Long deliveryAgentId;
    private Long preparationTime;
    private Long deliveryTime;
    private Long amount;
    private LocalDateTime createAt;
    private boolean isActive;
}
