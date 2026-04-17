package com.demo.awsrds.controller;

import com.demo.awsrds.model.Item;
import com.demo.awsrds.repository.ItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/items")
public class ItemController {

    @Autowired
    private ItemRepository itemRepository;

    // POST Endpoint: Creates a new item in the RDS database
    @PostMapping
    public Item createItem(@RequestBody Item item) {
        return itemRepository.save(item);
    }

    // GET Endpoint: Retrieves all items from the RDS database
    @GetMapping
    public List<Item> getAllItems() {
        return itemRepository.findAll();
    }
}