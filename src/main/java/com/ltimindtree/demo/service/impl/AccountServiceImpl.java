package com.ltimindtree.demo.service.impl;

import com.ltimindtree.demo.event.dto.CreateAccountEvent;
import com.ltimindtree.demo.event.dto.NewAccount;
import com.ltimindtree.demo.event.publisher.EventPublisher;
import com.ltimindtree.demo.service.AccountService;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

@Service
public class AccountServiceImpl implements AccountService {

    private final EventPublisher createAccountPublisher;

    public AccountServiceImpl(EventPublisher createAccountPublisher) {
        this.createAccountPublisher = createAccountPublisher;
    }

    @Override
    public void create(NewAccount account) throws RuntimeException {
        var createAccountEvent = new CreateAccountEvent();
        BeanUtils.copyProperties(account, createAccountEvent);
        createAccountPublisher.publishEvent(createAccountEvent);
    }
}
