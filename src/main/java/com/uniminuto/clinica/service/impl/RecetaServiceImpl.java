// src/main/java/com/uniminuto/clinica/service/impl/RecetaServiceImpl.java
package com.uniminuto.clinica.service.impl;

import com.uniminuto.clinica.entity.Cita;
import com.uniminuto.clinica.entity.Receta;
import com.uniminuto.clinica.repository.RecetaRepository;
import com.uniminuto.clinica.service.RecetaService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RecetaServiceImpl implements RecetaService {

    @Autowired
    private RecetaRepository recetaRepository;

    @Override
    public Receta guardarReceta(Receta receta) {
        return recetaRepository.save(receta);
    }

    
    @Override
    public List<Receta>listarRecetaPorFechaCreacionRegistro() {
        return recetaRepository.findAllByOrderByFechacreacionregistroDesc();
    }

    }
    
    
    
    
    
    

    
    
    
    
    
    
    
    
    
    
    

