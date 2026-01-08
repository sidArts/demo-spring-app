package com.ltimindtree.demo.dto;

import lombok.NoArgsConstructor;

@NoArgsConstructor
public class GreetingResponse extends BaseResponse {
    public GreetingResponse(String message, String status) {
        super(message, status);
    }
}
