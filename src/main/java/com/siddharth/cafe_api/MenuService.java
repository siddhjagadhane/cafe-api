package com.siddharth.cafe_api;

import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class MenuService {
    private final List<MenuProduct> menuItems = new ArrayList<>();
    private static final String FILE_NAME = "menu.csv";

    public MenuService() {
        // Seed initial items (or load from menu.csv if it already exists)
        if (Files.exists(Path.of(FILE_NAME))) {
            loadFromCsv();
        } else {
            menuItems.add(new MenuProduct("chai", "Beverage", 15.0));
            menuItems.add(new MenuProduct("Cold Coffee", "Beverage", 60.0));
            menuItems.add(new MenuProduct("Vada Pav", "Snack", 20.0));
            menuItems.add(new MenuProduct("samosa", "Snack", 25.0));
        }
    }

    public List<MenuProduct> getAllItems() {
        return menuItems;
    }

    public List<MenuProduct> getByCategory(String category) {
        return menuItems.stream()
                .filter(item -> item.getCategory().equalsIgnoreCase(category))
                .toList();
    }
    public Map<String , List<MenuProduct>> groupByCategory(){
        return menuItems.stream()
                .collect(Collectors.groupingBy(item->item.getCategory().toLowerCase()));
    }

    public MenuProduct getByNameOrThrow(String name) {
        return menuItems.stream()
                .filter(item -> item.getName().equalsIgnoreCase(name))
                .findFirst()
                .orElseThrow(() -> new ItemNotFoundException("Item Not Found: " + name));
    }

    public double getPriceOrDefault(String name, double defaultPrice) {
        return menuItems.stream()
                .filter(item -> item.getName().equalsIgnoreCase(name))
                .map(MenuProduct::getPrice)
                .findFirst()
                .orElse(defaultPrice);
    }

    public MenuProduct addItem(MenuProduct product) {
        if (product.getName() == null || product.getName().isBlank()) {
            throw new InvalidMenuItemException("Item name cannot be Blank");
        }
        if (product.getPrice() <= 0) {
            throw new InvalidMenuItemException("Price must be greater than 0");
        }
        menuItems.add(product);
        saveToCsv();
        return product;
    }

    public MenuProduct updateItem(String name, double newPrice) {
        if (newPrice <= 0) {
            throw new InvalidMenuItemException("Price must be greater than 0");
        }
        MenuProduct existing = getByNameOrThrow(name);
        existing.setPrice(newPrice);
        saveToCsv();
        return existing;
    }

    public void deleteItem(String name) {
        MenuProduct existing = getByNameOrThrow(name);
        menuItems.remove(existing);
        saveToCsv();
    }

    public List<String> getAffordableSortedNames(double maxPrice) {
        return menuItems.stream()
                .filter(item -> item.getPrice() <= maxPrice)
                .sorted(Comparator.comparingDouble(MenuProduct::getPrice))
                .map(MenuProduct::getName)
                .toList();
    }

    public Map<String, Double> totalPriceByCategory() {
        return menuItems.stream()
                .collect(Collectors.groupingBy(item -> item.getCategory().toLowerCase(),
                        Collectors.summingDouble(MenuProduct::getPrice)));
    }

    public void saveToCsv() {
        try {
            List<String> lines = menuItems.stream()
                    .map(item -> item.getName() + "," + item.getCategory() + "," + item.getPrice())
                    .toList();
            Files.write(Path.of(FILE_NAME), lines);
        } catch (IOException e) {
            throw new RuntimeException("Failed to save menu.csv", e);
        }
    }

    public void loadFromCsv() {
        try {
            List<String> lines = Files.readAllLines(Path.of(FILE_NAME));
            menuItems.clear();
            for (String line : lines) {
                String[] parts = line.split(",");
                if (parts.length == 3) {
                    menuItems.add(new MenuProduct(
                            parts[0].trim(),
                            parts[1].trim(),
                            Double.parseDouble(parts[2].trim())));
                }
            }
        } catch (IOException e) {
            throw new RuntimeException("Failed to load menu.csv", e);
        }
    }
}
