/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.menuservice.menuservice.controller;

/**
 *
 * @author HP
 */

import com.menuservice.menuservice.models.MenuItem;
import com.menuservice.menuservice.repository.MenuItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/menu")
@RequiredArgsConstructor // لإنشاء constructor لـ dependency injection تلقائياً
public class MenuController {

    private final MenuItemRepository menuItemRepository;

    // GET endpoint لاسترجاع جميع العناصر
    @GetMapping
    public List<MenuItem> getAllMenuItems() {
        return menuItemRepository.findAll();
    }

    // GET endpoint لاسترجاع عنصر معين بواسطة ID
    @GetMapping("/{id}")
    public MenuItem getMenuItemById(@PathVariable Long id) {
        return menuItemRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Menu item not found with id: " + id));
    }
    
   
}
