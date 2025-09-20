/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.uniminuto.clinica.apicontroller;

import com.uniminuto.clinica.api.CitaApi;
import com.uniminuto.clinica.entity.Cita;
import com.uniminuto.clinica.service.CitaService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author jeison
 */
@RestController
public class CitaApiController implements CitaApi {

    @Autowired
    private CitaService citaService;
    

    @Override
    public ResponseEntity<Cita> guardarCita(@RequestBody Cita cita) {
        Cita citaGuardada = citaService.guardarCita(cita);
        return ResponseEntity.ok(citaGuardada);
    }

    
@Override
public ResponseEntity<List<Cita>> listarCitaPorFechaHora() {
    List<Cita> citas = citaService.listarCitaPorFechaHora();
    return ResponseEntity.ok(citas);
        
}






}
