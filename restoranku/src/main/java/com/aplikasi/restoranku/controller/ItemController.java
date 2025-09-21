package com.aplikasi.restoranku.controller;
import com.aplikasi.restoranku.exception.ResourceNotFoundException;
import com.aplikasi.restoranku.model.Item;
import com.aplikasi.restoranku.repository.ItemRepository;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/items")
public class ItemController {

    private final ItemRepository itemRepository;

    public ItemController(ItemRepository itemRepository) {
        this.itemRepository = itemRepository;
    }

    @GetMapping
    public List getAllItems() {
        return itemRepository.findAll();
    }

    @GetMapping("/{id}")
    public Item getItem(@PathVariable Integer id) {
        return itemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Item dengan ID " + id + " tidak ditemukan"));
    }

    @PostMapping
    public Item createItem(@RequestBody Item item) {
        return itemRepository.save(item);
    }

    @PostMapping("/{id}/upload")
    public ResponseEntity<String> uploadImage(@PathVariable Integer id,
                                              @RequestParam("file") MultipartFile file) throws IOException {
        Item item = itemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Item tidak ditemukan"));

        String fileName = UUID.randomUUID() + "_" + file.getOriginalFilename();
        Path uploadPath = Paths.get("uploads/items");

        if (!Files.exists(uploadPath)) {
            Files.createDirectories(uploadPath);
        }

        Path filePath = uploadPath.resolve(fileName);
        Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

        item.setImg("/uploads/items/" + fileName); // simpan path ke DB
        itemRepository.save(item);

        return ResponseEntity.ok("Upload berhasil: " + item.getImg());
    }


    @PutMapping("/{id}")
    public Item updateItem(@PathVariable Integer id, @RequestBody Item itemDetails) {
        return itemRepository.findById(id)
                .map(item -> {
                    item.setItemName(itemDetails.getItemName());
                    item.setDescription(itemDetails.getDescription());
                    item.setPrice(itemDetails.getPrice());
                    return itemRepository.save(item);
                })
                .orElseThrow(() -> new ResourceNotFoundException("Item dengan ID " + id + " tidak ditemukan"));
    }

    @DeleteMapping("/{id}")
    public void deleteItem(@PathVariable Integer id) {
        Item item = itemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Item dengan ID " + id + " tidak ditemukan"));
        itemRepository.delete(item);
    }
}
