package com.restaurant.bai1.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DishController {

//    @Autowired
//    private DishService dishService;

    @GetMapping("/dishes")
    public String showDishList(Model model) {
//        model.addAttribute("dishes", dishService.getAllDishes());
        return "dish-list";
    }
}