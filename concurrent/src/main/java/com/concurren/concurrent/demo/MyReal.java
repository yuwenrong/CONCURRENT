package com.concurren.concurrent.demo;

/**
 * @author ycd0075
 * @date 2023-03-24 11:49
 */
public class MyReal implements MyInterface {
    @Override
    public String printName() {
        try{
            Thread.sleep(1000L);
            return "test";
        } catch (Exception e){
            return "failed test";
        }
    }
}
