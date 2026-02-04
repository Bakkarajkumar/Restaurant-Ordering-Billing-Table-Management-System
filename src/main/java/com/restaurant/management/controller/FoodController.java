package com.restaurant.management.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.restaurant.management.model.Food;
import com.restaurant.management.service.FoodService;

@Controller
@RequestMapping("/food")
public class FoodController {

    @Autowired
    private FoodService foodService;

    @GetMapping("/add")
    public String addFoodForm(Model model) {
        model.addAttribute("food", new Food());
        return "add-food";
    }

    @PostMapping("/save")
    public String saveFood(@ModelAttribute Food food) {
        foodService.saveFood(food);
        return "redirect:/food/list";
    }

    @GetMapping("/list")
    public String listFood(Model model) {
        List<Food> foods = foodService.getAllFoods();
        model.addAttribute("foods", foods);
        return "food-list";
    }
}
