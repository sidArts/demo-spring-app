package com.ltimindtree.demo.service;

import com.ltimindtree.demo.event.dto.NewAccount;

public interface AccountService {
    void create(NewAccount account) throws RuntimeException;
}
