package org.pk25.service;


import org.pk25.domain.Item;
import org.pk25.repository.ItemRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ItemService {

    private final ItemRepository repo;

    public ItemService(ItemRepository repo) {
        this.repo = repo;
    }

    public Item createItem(Item item) {
        return repo.save(item);
    }

    public Item updateItem(Long id, Item updated) {
        return repo.findById(id).map(existing -> {
            existing.setName(updated.getName());
            existing.setDescription(updated.getDescription());
            return repo.save(existing);
        }).orElse(null);
    }

    public boolean deleteItem(Long id) {
        if (repo.existsById(id)) {
            repo.deleteById(id);
            return true;
        }
        return false;
    }

    public Item getItem(Long id) {
        Optional<Item> item = repo.findById(id);
        return item.orElse(null);
    }

    public List<Item> getAllItems() {
        return repo.findAll();
    }
}
