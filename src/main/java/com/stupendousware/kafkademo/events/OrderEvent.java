package com.stupendousware.kafkademo.events;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class OrderEvent {
    long id;
    String content;
}
