package com.ltimindtree.demo.event.publisher;

import com.ltimindtree.demo.event.dto.BaseEvent;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;

@Component
public class CreateAccountPublisher extends BaseEventPublisher {

    public CreateAccountPublisher(ApplicationEventPublisher applicationEventPublisher) {
        super(applicationEventPublisher);
    }

    @Override
    public void publishEvent(BaseEvent event) {
        System.out.println("CreateAccountEvent Published: " + event);
        applicationEventPublisher.publishEvent(event);
    }
}
