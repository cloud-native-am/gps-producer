package com.musabeli.gps_producer.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.musabeli.gps_producer.dto.CoordenadaDTO;
import com.musabeli.gps_producer.services.GPSProducerService;

import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api/gps")
@Slf4j
public class GPSController {

    @Autowired
    private GPSProducerService producerService;

    @PostMapping("/coordenadas")
    public ResponseEntity<String> sendCoordinates(@RequestBody CoordenadaDTO coordenadaDTO) {
        log.info("Recibiendo actualización GPS desde Postman - Patente: {}", coordenadaDTO.getPatente());
        
        try {
            producerService.sendGPSCoordinate(coordenadaDTO);
            return ResponseEntity.status(HttpStatus.OK)
                    .body("Coordenada de patente " + coordenadaDTO.getPatente() + " enviada a RabbitMQ exitosamente");
        } catch (Exception e) {
            log.error("Error al enviar coordenada: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error al enviar coordenada: " + e.getMessage());
        }
    }

}
