package com.restaurant.management.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.restaurant.management.model.RestaurantTable;
import com.restaurant.management.service.RestaurantTableService;

@Controller
@RequestMapping("/tables")
public class RestaurantTableController {

    @Autowired
    private RestaurantTableService service;

    @GetMapping("/add")
    public String addTableForm(Model model) {
        model.addAttribute("table", new RestaurantTable());
        return "add-table";
    }

    @PostMapping("/save")
    public String saveTable(@ModelAttribute RestaurantTable table) {
        table.setStatus("AVAILABLE");
        service.saveTable(table);
        return "redirect:/tables/list";
    }

    @GetMapping("/list")
    public String listTables(Model model) {
        List<RestaurantTable> tables = service.getAllTables();
        model.addAttribute("tables", tables);
        return "table-list";
    }
}
