package com.ltimindtree.demo.event.publisher;

import com.ltimindtree.demo.event.dto.BaseEvent;

public interface EventPublisher {
    void publishEvent(BaseEvent event) throws RuntimeException;
}
