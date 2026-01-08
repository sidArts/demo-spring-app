package com.ltimindtree.demo.event.listener;

import com.ltimindtree.demo.event.dto.BaseEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class CreateAccountEventListener extends BaseEventListener {

    @EventListener
    @Override
    public void handleEvent(BaseEvent event) throws RuntimeException {
        System.out.println("CreateAccountEvent handled: " + event);
    }
}
