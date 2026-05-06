package com.jsp.Inventory.Repository;

import com.jsp.Inventory.Entity.InventoryModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigInteger;

@Repository
public interface InventoryRepository extends JpaRepository<InventoryModel, BigInteger> {
    @Query(value = "SELECT stock_count FROM inventory_model WHERE product_id=:productId;",nativeQuery = true)
    public Long findByProductId(@Param("productId") BigInteger productID);

}
