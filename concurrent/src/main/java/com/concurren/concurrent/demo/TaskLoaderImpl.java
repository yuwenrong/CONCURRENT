package com.concurren.concurrent.demo;

/**
 * @author ycd0075
 * @date 2023-07-28 17:23
 */
public class TaskLoaderImpl implements TaskLoader{
    @Override
    public Object load(Object o) throws InterruptedException {
        System.out.println("load : " + o + ":" + Thread.currentThread().getId());
        return o;
    }
}
