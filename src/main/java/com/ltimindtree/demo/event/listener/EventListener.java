package com.ltimindtree.demo.event.listener;

import com.ltimindtree.demo.event.dto.BaseEvent;

public interface EventListener {
    void handleEvent(BaseEvent event) throws RuntimeException;
}
