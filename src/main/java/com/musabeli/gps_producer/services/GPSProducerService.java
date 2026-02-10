package com.musabeli.gps_producer.services;

import java.time.LocalDateTime;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.musabeli.gps_producer.dto.CoordenadaDTO;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class GPSProducerService {

    @Autowired
    private RabbitTemplate rabbitTemplate;

    @Value("${rabbitmq.exchange.name}")
    private String exchangeName;
    
    @Value("${rabbitmq.routing.key}")
    private String routingKey;

    public void sendGPSCoordinate(CoordenadaDTO coordenada) {
        log.info("Enviando coordenada GPS a RabbitMQ - Patente: {}, Lat: {}, Lng: {}, Fecha: {}", 
                 coordenada.getPatente(), 
                 coordenada.getLatitud(), 
                 coordenada.getLongitud(), 
                 coordenada.getFecha());

        // setear fecha desde el servidor
        coordenada.setFecha(LocalDateTime.now());

        rabbitTemplate.convertAndSend(exchangeName, routingKey, coordenada);
        
        log.info("Coordenada enviada exitosamente a RabbitMQ");
    }


}
