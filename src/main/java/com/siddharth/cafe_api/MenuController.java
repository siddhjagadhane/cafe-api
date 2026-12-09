package com.siddharth.cafe_api;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/menu")
public class MenuController {

    private final MenuService menuService;

    public MenuController (MenuService menuService){
        this.menuService = menuService;
    }
    @GetMapping
    public List<MenuProduct> getAllItems(){
        return menuService.getAllItems();
    }

    @GetMapping("/{name}")
    public MenuProduct getByName(@PathVariable String name){
        return menuService.getByNameOrThrow(name);
    }

    @GetMapping("/category/{category}")
    public List<MenuProduct> getByCategory(@PathVariable String category){
        return menuService.getByCategory(category);
    }

    @GetMapping("/affordable")
    public List<String> getAffordable(@RequestParam(defaultValue = "60") double max){
        return menuService.getAffordableSortedNames(max);
    }

    @GetMapping("/grouped")
    public Map<String, List <MenuProduct>> groupByCategory(){
        return menuService.groupByCategory();
    }

    @GetMapping("/totals")
    public Map<String, Double> totalPriceByCategory(){
        return menuService.totalPriceByCategory();
    }

    @GetMapping("/price/{name}")
    public double getPriceOrDefault(@PathVariable String name,
                                    @RequestParam(defaultValue = "0.0") double defaultPrice){
        return menuService.getPriceOrDefault(name,defaultPrice);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public MenuProduct addItem(@RequestBody MenuProduct product){
        return menuService.addItem(product);
    }

    @PutMapping("/{name}")
    public MenuProduct updatePrice(@PathVariable String name, @RequestParam double price){
        return menuService.updateItem(name, price);
    }

    @DeleteMapping("/{name}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteItem(@PathVariable String name){
        menuService.deleteItem(name);
    }


}
