package com.concurren.concurrent.demo;
@FunctionalInterface
public interface ThriftAsyncCall {

    void invoke() throws Exception ;
}
