package com.ltimindtree.demo.event.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@EqualsAndHashCode(callSuper = true)
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateAccountEvent extends BaseEvent {
    private String accountId;
    private String status;
    private String accountHolderName;
}
