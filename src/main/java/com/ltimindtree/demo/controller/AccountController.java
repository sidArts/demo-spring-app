package com.ltimindtree.demo.controller;

import com.ltimindtree.demo.event.dto.NewAccount;
import com.ltimindtree.demo.service.AccountService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/accounts")
public class AccountController {

    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    @PostMapping("/create")
    public void createAccount(@RequestBody NewAccount newAccount) {
        // todo save to db

        // publish event
        accountService.create(newAccount);
    }
}
