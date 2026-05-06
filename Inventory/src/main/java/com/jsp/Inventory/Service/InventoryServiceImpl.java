package com.jsp.Inventory.Service;

import com.jsp.Inventory.Dto.InventoryDto;
import com.jsp.Inventory.Entity.InventoryModel;
import com.jsp.Inventory.Repository.InventoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.math.BigInteger;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

@Service
public class InventoryServiceImpl implements InventoryService{

    @Autowired
    InventoryRepository inventoryRepository;
    @Autowired
    WebClient webClient;

    @Override
    public Long processGetStockCount(BigInteger productID) {

        return inventoryRepository.findByProductId(productID);
    }

    @Override
    public void syncInventory() {
        List<InventoryDto> dtos = webClient.get().uri("/getAllProducts").retrieve().bodyToFlux(InventoryDto.class).collectList().block();
        List<InventoryModel> inventoryModels = dtos.stream().map(dto -> {
            InventoryModel inventoryModel = new InventoryModel();
            inventoryModel.setAltkey(generateAltKey());
            inventoryModel.setProductId(dto.getAltkey());
            inventoryModel.setStockCount(dto.getQuantity());
            return inventoryModel;
        }).toList();
        inventoryRepository.saveAll(inventoryModels);
    }
    public BigInteger generateAltKey() {
        return new BigInteger(ThreadLocalRandom.current().nextInt(Integer.MAX_VALUE) + "");
    }


}
