package com.waybill.ordertracking.payment.messaging;

import com.waybill.ordertracking.events.Events;
import com.waybill.ordertracking.events.Topics;
import org.apache.avro.specific.SpecificRecord;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class PaymentEventPublisher {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public PaymentEventPublisher(KafkaTemplate<String, Object> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void publish(SpecificRecord event) {
        kafkaTemplate.send(Topics.PAYMENT_EVENTS, Events.orderId(event).toString(), event);
    }
}
