package com.jsp.Inventory.Service;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigInteger;

public interface InventoryService {
    Long processGetStockCount(BigInteger productID);

    void syncInventory();

}
