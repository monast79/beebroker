package ru.crimea.beelife.broker.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.ObjectWriter;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Service;
import ru.crimea.beelife.broker.dto.BeehiveWeightDto;
import ru.crimea.beelife.broker.model.BeehiveWeight;
import ru.crimea.beelife.broker.repository.BeehiveWeightRepository;

import java.util.concurrent.CompletableFuture;

@Service
@Slf4j
public class BeehiveWeightService {

    private final KafkaTemplate<Object, String> kafkaTemplate;

    @Value("${ru.crimea.beelife.topic.beehive.weights}")
    private String topicBeehiveWeights;

    @Autowired
    private BeehiveWeightRepository beehiveWeightRepository;

    @Autowired
    public BeehiveWeightService(KafkaTemplate<Object, String> kafkaBeehiveWeightTemplate) {
        this.kafkaTemplate = kafkaBeehiveWeightTemplate;
    }

    public CompletableFuture<SendResult<Object, String>> sendBeehiveWeightEvent(BeehiveWeightDto dto) throws JsonProcessingException {

        ObjectWriter ow = new ObjectMapper().writer().withDefaultPrettyPrinter();
        String json = ow.writeValueAsString(dto);
        return kafkaTemplate.send(topicBeehiveWeights, json);
    }

    @KafkaListener(topics = "${ru.crimea.beelife.topic.beehive.weights}", groupId = "${ru.crimea.beelife.beehive.weight.group.id}")
    public void consumeBeehiveWeight(ConsumerRecord<String, String> record) throws JsonProcessingException {
        String json = record.value();
        ObjectMapper mapper = new ObjectMapper();
        BeehiveWeightDto dto = mapper.readValue(json, BeehiveWeightDto.class);

        BeehiveWeight beehiveWeight = new BeehiveWeight();
        beehiveWeight.setBeehiveId(dto.getBeehiveId());
        beehiveWeight.setMeasure(new java.sql.Timestamp(dto.getCreated().getTime()));
        beehiveWeight.setWeight(dto.getWeight());
        beehiveWeightRepository.save(beehiveWeight);

        log.info("=> consumed {}", dto.toString());
    }
}
