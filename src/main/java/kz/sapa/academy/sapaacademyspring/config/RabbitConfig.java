package kz.sapa.academy.sapaacademyspring.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.rabbit.config.SimpleRabbitListenerContainerFactory;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {

    @Bean
    public RabbitTemplate rabbitTemplate(
            ConnectionFactory cf,
            @Value("${rabbit.config.exchange.name}") String exchange,
            @Value("${rabbit.config.routing.key.name}") String rk,
            MessageConverter jsonMessageConverter
    ) {
        RabbitTemplate t = new RabbitTemplate(cf);
        t.setExchange(exchange);
        t.setRoutingKey(rk);

        t.setMandatory(true);
        t.setMessageConverter(jsonMessageConverter);
        t.setReturnsCallback(ret ->
                System.err.printf("UNROUTABLE reply=%s exch=%s rk=%s%n",
                        ret.getReplyText(), ret.getExchange(), ret.getRoutingKey()));

        t.setConfirmCallback((corr, ack, cause) ->
                System.out.printf("CONFIRM ack=%s cause=%s%n", ack, cause));
        return t;
    }

    @Bean
    public MessageConverter jsonMessageConverter() {
        return new Jackson2JsonMessageConverter();
    }

    @Bean
    public SimpleRabbitListenerContainerFactory rabbitListenerContainerFactory(
            ConnectionFactory cf,
            MessageConverter jsonMessageConverter
    ) {
        var factory = new SimpleRabbitListenerContainerFactory();
        factory.setConnectionFactory(cf);
        factory.setMessageConverter(jsonMessageConverter);
        return factory;
    }

    @Bean
    public Queue myQueue(@Value("${rabbit.config.queue.name}") String q) {
        return new Queue(q, true);
    }

    @Bean
    public DirectExchange myDirectExchange(@Value("${rabbit.config.exchange.name}") String ex) {
        return new DirectExchange(ex, true, false);
    }

    @Bean
    public Binding binding(Queue q, DirectExchange ex,
                           @Value("${rabbit.config.routing.key.name}") String rk) {
        return BindingBuilder.bind(q).to(ex).with(rk);
    }
}
