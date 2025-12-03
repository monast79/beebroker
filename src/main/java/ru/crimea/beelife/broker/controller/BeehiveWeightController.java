package ru.crimea.beelife.broker.controller;


import com.fasterxml.jackson.core.JsonProcessingException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.kafka.support.SendResult;
import org.springframework.web.bind.annotation.*;
import ru.crimea.beelife.broker.dto.BeehiveWeightDto;
import ru.crimea.beelife.broker.service.BeehiveWeightService;

import java.util.Date;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

@RestController
@RequestMapping("/beehive/weights")
public class BeehiveWeightController {

    @Autowired
    private BeehiveWeightService beehiveWeightService;

    @PostMapping("/create")
    public ResponseEntity<String> postModelToKafka(@RequestBody BeehiveWeightDto dto)
            throws InterruptedException, ExecutionException, JsonProcessingException {
        dto.setCreated(new Date());
        CompletableFuture<SendResult<Object, String>> result = beehiveWeightService.sendBeehiveWeightEvent(dto);
        return new ResponseEntity<>(result.get().getProducerRecord().value(), HttpStatus.OK);
    }
}
