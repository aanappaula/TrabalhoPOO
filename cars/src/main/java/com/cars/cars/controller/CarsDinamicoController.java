package com.cars.cars.controller;

import com.cars.cars.dto.CriarCarsRequest;
import com.cars.cars.dto.EditarCarsRequest;
import com.cars.cars.service.CarsService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import java.util.Optional;

@Controller
@RequestMapping("/cars2")
public class CarsDinamicoController {

    private final CarsService carsService;

    public CarsDinamicoController(CarsService carsService) {
        this.carsService = carsService;
    }

    // Listar todos os carros
    @GetMapping
    public ModelAndView index() {
        var mv = new ModelAndView("cars/lista_dinamica");
        var lista = carsService.findAll();
        mv.addObject("cars", lista);
        return mv;
    }

    // Listar carros agrupados por marca
    @GetMapping("/agrupado-por-marca")
    public ModelAndView agrupadoPorMarca() {
        var mv = new ModelAndView("cars/agrupado_por_marca");
        var lista = carsService.obterTodosAgrupadosPorMarca();
        mv.addObject("marcas", lista);
        return mv;
    }

    // Exibir um carro aleatório
    @GetMapping("/aleatorio")
    public ModelAndView aleatorio() {
        Optional<?> optional = carsService.obterUmCarsAleatoriamente();
        if (optional.isEmpty()) {
            return new ModelAndView("cars/no_cars");
        }
        var mv = new ModelAndView("cars/random_cars");
        mv.addObject("carro", optional.get());
        return mv;
    }

    // Criar carro - GET exibe o formulário
    @GetMapping("/criar")
    public ModelAndView criar() {
        var mv = new ModelAndView("cars/new_cars");
        mv.addObject("criarCarsRequest", new CriarCarsRequest(
                "", "", null, "", "", null, "", ""
        ));
        return mv;
    }

    // Criar carro - POST salva
    @PostMapping("/criar")
    public ModelAndView criar(@ModelAttribute CriarCarsRequest request) {
        try {
            var carro = carsService.criar(request);
            return new ModelAndView("redirect:/cars2/" + carro.getId());
        } catch (Exception e) {
            var mv = new ModelAndView("cars/new_cars");
            mv.addObject("criarCarsRequest", request);
            mv.addObject("erro", e.getMessage());
            return mv;
        }
    }

    // Editar carro - GET exibe o formulário
    @GetMapping("/editar/{id}")
    public ModelAndView editar(@PathVariable("id") Long id) {
        var optional = carsService.obterPeloId(id);
        if (optional.isEmpty()) {
            return new ModelAndView("cars/no_cars");
        }
        var carro = optional.get();
        var request = new EditarCarsRequest(
                carro.getId(),
                carro.getMarca(),
                carro.getModelo(),
                carro.getAno(),
                carro.getCor(),
                carro.getPlaca(),
                carro.getPreco(),
                carro.getTipoCombustivel(),
                carro.getFotoUrl()
        );
        var mv = new ModelAndView("cars/edit_cars");
        mv.addObject("editarCarsRequest", request);
        return mv;
    }

    // Editar carro - POST salva
    @PostMapping("/editar")
    public ModelAndView editar(@ModelAttribute EditarCarsRequest request) {
        try {
            var carro = carsService.editar(request);
            return new ModelAndView("redirect:/cars2/" + carro.getId());
        } catch (Exception e) {
            var mv = new ModelAndView("cars/edit_cars");
            mv.addObject("editarCarsRequest", request);
            mv.addObject("erro", e.getMessage());
            return mv;
        }
    }

    // Visualizar carro - restringindo {id} para apenas números
    @GetMapping("/{id:[0-9]+}")
    public ModelAndView visualizar(@PathVariable("id") Long id) {
        var optional = carsService.obterPeloId(id);
        if (optional.isEmpty()) {
            return new ModelAndView("cars/no_cars");
        }
        var mv = new ModelAndView("cars/view_cars");
        mv.addObject("cars", optional.get());
        return mv;
    }

    // Deletar carro
    @DeleteMapping("/{id:[0-9]+}")
    public String deletar(@PathVariable("id") Long id) {
        carsService.deletarPeloId(id);
        return "redirect:/cars2";
    }

}
