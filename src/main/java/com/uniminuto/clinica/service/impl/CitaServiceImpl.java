package com.uniminuto.clinica.service.impl;

import com.uniminuto.clinica.entity.Cita;
import com.uniminuto.clinica.entity.Medico;
import com.uniminuto.clinica.entity.Paciente;
import com.uniminuto.clinica.repository.CitaRepository;
import com.uniminuto.clinica.repository.MedicoRepository;
import com.uniminuto.clinica.repository.PacienteRepository;
import com.uniminuto.clinica.service.CitaService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;


@Service
public class CitaServiceImpl implements CitaService {
    @Autowired
    private CitaRepository citaRepository;
    @Autowired
    private MedicoRepository medicoRepository;
    @Autowired
    private PacienteRepository pacienteRepository;

    @Override
    public Cita guardarCita(Cita cita) {
        Medico medico = medicoRepository.findById(cita.getMedico().getId())
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Médico no encontrado, verifique el ID proporcionado"));
        Paciente paciente = pacienteRepository.findById(cita.getPaciente().getId())
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Paciente no encontrado, verifique el ID proporcionado"));
        cita.setMedico(medico);
        cita.setPaciente(paciente);
        return citaRepository.save(cita);
    }

    
    
    @Override
    public List<Cita>listarCitaPorFechaHora() {
        return citaRepository.findAllByOrderByFechaHoraDesc();
    }
}

    
