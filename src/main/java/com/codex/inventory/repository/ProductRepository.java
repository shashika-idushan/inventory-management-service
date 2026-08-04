package com.codex.inventory.repository;

import com.codex.inventory.entity.Product;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ProductRepository {
    private final Map<Long,Product> storage = new HashMap<>();

    public void save(Product product){
        storage.put(product.getId(),product);
    }

    public Product findById(Long id){
        return storage.get(id);
    }

    public List<Product> findAll(){
        return new ArrayList<>(storage.values());
    }
    public void delete(Long id){
        storage.remove(id);
    }
}
