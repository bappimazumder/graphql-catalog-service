package com.bappi.service;

import com.bappi.client.InventoryClient;
import com.bappi.dto.Item;
import com.bappi.dto.ItemRequestDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CatalogService {

    @Autowired
    private InventoryClient inventoryClient;

    public List<Item> viewProducts(){
        return inventoryClient.viewProducts();
    }

    public List<Item> viewProductsByCategory(String category){
        return inventoryClient.viewProductsByCategory(category);
    }

    public Item receiveNewShipment(ItemRequestDto itemRequestDto){
        return inventoryClient.receiveNewShipment(itemRequestDto);
    }
}
