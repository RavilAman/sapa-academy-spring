package kz.sapa.academy.sapaacademyspring.listener;

import kz.sapa.academy.sapaacademyspring.model.StudentInfo;
import lombok.extern.log4j.Log4j2;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.support.AmqpHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.stereotype.Component;

@Log4j2
@Component
public class MyQueueListener {

    @RabbitListener(queues = "${rabbit.config.queue.name}")
    public void onMessage(StudentInfo body,
                          @Header(AmqpHeaders.CONSUMER_QUEUE) String queueName,
                          @Header(value = AmqpHeaders.RECEIVED_ROUTING_KEY, required = false) String rk) {
        log.info("Received from queue='{}', rk='{}': {}", queueName, rk, body);
        // дальше что-то делаем
    }
}
