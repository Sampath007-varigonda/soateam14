package com.quickbite.restaurant.controller;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.quickbite.restaurant.model.MenuItem;
import com.quickbite.restaurant.service.MenuItemService;

@RestController
@RequestMapping("/api/menu")
public class MenuItemController {

    private final MenuItemService menuItemService;

    public MenuItemController(MenuItemService menuItemService) {
        this.menuItemService = menuItemService;
    }

    // Add menu item
    @PostMapping
    public ResponseEntity<MenuItem> addMenuItem(
            @RequestBody MenuItem menuItem) {

        MenuItem savedMenuItem =
                menuItemService.addMenuItem(menuItem);

        return new ResponseEntity<>(
                savedMenuItem,
                HttpStatus.CREATED
        );
    }
    // Get all menu items
    @GetMapping
    public ResponseEntity<List<MenuItem>> getAllMenuItems() {

        return ResponseEntity.ok(
                menuItemService.getAllMenuItems()
        );
    }

    // Get menu items by restaurant
    @GetMapping("/restaurant/{restaurantId}")
    public ResponseEntity<List<MenuItem>> getMenuItemsByRestaurant(
            @PathVariable Long restaurantId) {

        return ResponseEntity.ok(
                menuItemService.getMenuItemsByRestaurant(restaurantId)
        );
    }

    // Get menu item by ID
    @GetMapping("/{id}")
    public ResponseEntity<MenuItem> getMenuItemById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                menuItemService.getMenuItemById(id)
        );
    }

    // Delete menu item
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteMenuItem(
            @PathVariable Long id) {

        menuItemService.deleteMenuItem(id);

        return ResponseEntity.ok(
                "Menu item deleted successfully"
        );
    }
}