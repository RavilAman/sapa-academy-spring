package kz.sapa.academy.sapaacademyspring.controller;

import kz.sapa.academy.sapaacademyspring.model.StudentInfo;
import lombok.extern.log4j.Log4j2;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Log4j2
@RestController
@RequestMapping("/test")
public class SendController {

    private final String exchangeName;
    private final String routingKeyName;
    private final RabbitTemplate rabbitTemplate;

    public SendController(
            RabbitTemplate rabbitTemplate,
            @Value("${rabbit.config.exchange.name}") String exchangeName,
            @Value("${rabbit.config.routing.key.name}") String routingKeyName
    ) {
        this.exchangeName = exchangeName;
        this.rabbitTemplate = rabbitTemplate;
        this.routingKeyName = routingKeyName;
    }

    @PostMapping
    public void send(@RequestBody StudentInfo info) {
        log.info("Sending message: {}", info);
        rabbitTemplate.convertAndSend(routingKeyName, info);
        log.info("Sent to exchange='{}' rk='{}'", exchangeName, routingKeyName);
    }
}

