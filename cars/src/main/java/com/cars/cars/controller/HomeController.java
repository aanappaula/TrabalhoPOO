package com.cars.cars.controller;

import com.cars.cars.service.CarsService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
@RequestMapping("/")
public class HomeController {
    private final CarsService carsService;

    public HomeController(CarsService carsService) {
        this.carsService = carsService;
    }

    // Mapeia a url raiz para o arquivo html home.html
    // GET
    @GetMapping
    public String home() {
        return "index";
    }

    @GetMapping
    @RequestMapping("/criar-cars")
    public ModelAndView criarCars() {
        carsService.adicionarCars();
        return new ModelAndView("redirect:/cars2");
    }

    @GetMapping
    @RequestMapping("/deletar-cars")
    public ModelAndView deletarCars() {
        carsService.deletarTudo();
        return new ModelAndView("redirect:/cars2");
    }

}
