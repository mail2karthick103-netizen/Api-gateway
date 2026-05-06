package com.jsp.Inventory.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

import java.math.BigInteger;

@Entity
@Data
@Table(name = "inventory_model")
public class InventoryModel {
    @Id
    @Column(name = "alt_key")
    private BigInteger altkey;
    @Column(name = "product_id")
    private BigInteger productId;
    @Column(name = "stock_count")
    private Long stockCount;
}

