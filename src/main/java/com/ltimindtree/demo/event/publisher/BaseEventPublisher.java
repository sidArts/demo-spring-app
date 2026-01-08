package com.ltimindtree.demo.event.publisher;


import com.ltimindtree.demo.event.dto.BaseEvent;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;

public abstract class BaseEventPublisher implements EventPublisher {
    protected final ApplicationEventPublisher applicationEventPublisher;

    public BaseEventPublisher(ApplicationEventPublisher applicationEventPublisher) {
        this.applicationEventPublisher = applicationEventPublisher;
    }
}
