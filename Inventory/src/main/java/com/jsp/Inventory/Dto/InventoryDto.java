package com.jsp.Inventory.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;

import java.math.BigInteger;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class InventoryDto {
    private String productName;
    private long quantity;
    private double price;
    private BigInteger altkey;



}
