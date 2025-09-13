/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.siamtech.restaurant.menuservice.service;

import com.menuservice.menuservice.models.MenuItem;
import com.menuservice.menuservice.repository.MenuItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service // Marks this class as a Spring Service Bean
@RequiredArgsConstructor // Automatically creates a constructor for dependency injection
public class MenuService {

    // Spring automatically injects the Repository here
    private final MenuItemRepository menuItemRepository;

    // Business Logic: Get all menu items
    public List<MenuItem> getAllMenuItems() {
        return menuItemRepository.findAll();
    }

    // Business Logic: Get a specific menu item by its ID
    public MenuItem getMenuItemById(Long id) {
        Optional<MenuItem> menuItem = menuItemRepository.findById(id);
        if (menuItem.isPresent()) {
            return menuItem.get();
        } else {
            // It's better to throw a custom exception here
            throw new RuntimeException("Menu item not found with id: " + id);
        }
    }

    // Business Logic: Create a new menu item
    public MenuItem createMenuItem(MenuItem menuItem) {
        // You can add validation logic here before saving
        return menuItemRepository.save(menuItem);
    }

    // You can add more business logic here: update, delete, find by name, etc.
}