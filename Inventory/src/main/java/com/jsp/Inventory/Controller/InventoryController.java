package com.jsp.Inventory.Controller;

import com.jsp.Inventory.Service.InventoryServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigInteger;

@RestController
public class InventoryController {


    @Autowired
    InventoryServiceImpl inventoryService;
    @GetMapping(value = "/getStockCount/{productId}")
    public Long getStockCount(@PathVariable("productId") BigInteger productID){
        return inventoryService.processGetStockCount(productID);
    }
    @PostMapping(value = "/uploadInventory")
    public void uploadInventory(){
        inventoryService.syncInventory();
    }
}
