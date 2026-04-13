package com.example.bai2.service;

import com.example.bai2.model.Dish;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class DishService {

    public List<Dish> getAllDishes() {
        List<Dish> dishes = new ArrayList<>();
        dishes.add(new Dish(1, "Bún bò Huế", 250000, true));
        dishes.add(new Dish(2, "Tôm hùm Alastka", 1500000, false));
        dishes.add(new Dish(3, "Bò Wagyu nướng tảng", 800000, true));
        dishes.add(new Dish(4, "Gáo nước mưa", 10000, false));
        dishes.add(new Dish(5, "Nước lọc", 15000, true));

        return dishes;
    }
}