package com.mora.spring.app.springboot_mora.controllers;

import java.util.HashMap;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mora.spring.app.springboot_mora.models.Empleados;




@RestController
@RequestMapping("/api")


public class EjemploRestController {
    @GetMapping(path = "/detalles_infoR")


    public Map<String, Object> detalles_infoR(){

        Empleados empleado1 = new Empleados("Eduardo","Salazar","Teolocholco","Marido",23, 123456789, 001);

        Map<String, Object> respuesta = new HashMap<>();
        respuesta.put("Información",empleado1);
        respuesta.put("Empleado","Datos empleado");

        return respuesta;
    }

}
