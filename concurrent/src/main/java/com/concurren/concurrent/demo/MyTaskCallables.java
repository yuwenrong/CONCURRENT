package com.concurren.concurrent.demo;

import java.util.UUID;

/**
 * @author ycd0075
 * @date 2023-07-06 14:30
 */
public class MyTaskCallables implements MyCallable<String> {
    @Override
    public String call() throws Exception {
        System.out.println(UUID.randomUUID());
        return "MyTaskCallables";
    }
}
