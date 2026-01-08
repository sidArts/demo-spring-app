package com.ltimindtree.demo.event.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class NewAccount {
    private String accountId;
    private String status;
    private String accountHolderName;
    private String address;
    private String panId;
    private String aadhaarId;
}
