package com.cars.cars.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
@RequestMapping("/cars")
public class CarsController {
    @GetMapping
    public ModelAndView index() {
        var mv = new ModelAndView("cars/lista_fixa");
        return mv;
    }
}
