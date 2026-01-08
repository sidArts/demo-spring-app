package com.ltimindtree.demo.event.dto;

import lombok.Data;
import lombok.ToString;

import java.io.Serializable;

@Data
@ToString
public class BaseEvent implements Serializable {

    private String message;
}
