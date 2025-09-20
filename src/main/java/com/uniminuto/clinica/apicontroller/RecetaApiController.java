/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.uniminuto.clinica.apicontroller;

import com.uniminuto.clinica.api.RecetaApi;
import com.uniminuto.clinica.entity.Cita;
import com.uniminuto.clinica.entity.Receta;
import com.uniminuto.clinica.service.RecetaService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author jeison
 */
@RestController
public class RecetaApiController implements RecetaApi {
    
       @Autowired
    private RecetaService recetaService; 
    
           @Override
    public ResponseEntity<Receta> guardarReceta(Receta receta) {
        Receta recetaGuardada = recetaService.guardarReceta(receta);
        return ResponseEntity.ok(recetaGuardada);
    
    

    }
@Override
public ResponseEntity<List<Receta>> listarRecetaPorFechaCreacionRegistro() {
    List<Receta> recetas = recetaService.listarRecetaPorFechaCreacionRegistro();
    return ResponseEntity.ok(recetas);
    
    }
}