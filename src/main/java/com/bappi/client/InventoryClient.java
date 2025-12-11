package com.bappi.client;

import com.bappi.dto.Item;
import com.bappi.dto.ItemRequestDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.client.HttpGraphQlClient;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class InventoryClient {

    @Autowired
    private HttpGraphQlClient graphQlClient;

    public List<Item> viewProducts(){

        String graphQuery = "query GetProducts {\n" +
                "    getProducts {\n" +
                "        name\n" +
                "        price\n" +
                "        stock\n" +
                "    }\n" +
                "}";

        List<Item> products = graphQlClient.document(graphQuery).retrieve("getProducts").toEntityList(Item.class).block();

        return products;
    }

    public List<Item> viewProductsByCategory(String category){

        String graphQlQuery = String.format("query GetProductsByCategory {\n" +
                "    getProductsByCategory(category: \"%s\") {\n" +
                "        name\n" +
                "        category\n" +
                "        price\n" +
                "        stock\n" +
                "    }\n" +
                "}",category);

        return graphQlClient.document(graphQlQuery).retrieve("getProductsByCategory").toEntityList(Item.class).block();
    }

    public Item receiveNewShipment(ItemRequestDto requestDto){

        String graphQlquery = String.format("mutation ReceiveNewShipment {\n" +
                "    receiveNewShipment(id: \"%s\", quantity: %d) {\n" +
                "        name\n" +
                "        category\n" +
                "        price\n" +
                "        stock\n" +
                "    }\n" +
                "}\n", requestDto.getId(),requestDto.getQty());
        return graphQlClient.document(graphQlquery).retrieve("receiveNewShipment").toEntity(Item.class).block();


    }

}
