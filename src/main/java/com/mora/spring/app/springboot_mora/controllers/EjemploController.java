package com.mora.spring.app.springboot_mora.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.mora.spring.app.springboot_mora.models.Empleados;


@Controller
public class EjemploController {


    @GetMapping("/detalles_info")

    public String info(Model model){

        Empleados empleado1 = new Empleados("Eduardo","Salazar","Teolocholco","Marido",23, 123456789, 001);

        model.addAttribute("empleado", empleado1);


        return "detalles_info";
    }

}
