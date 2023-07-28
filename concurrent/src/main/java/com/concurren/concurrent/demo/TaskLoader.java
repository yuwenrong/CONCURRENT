package com.concurren.concurrent.demo;

/**
 * @author ycd0075
 * @date 2023-07-28 17:16
 */
@FunctionalInterface
public interface TaskLoader<T,P> {

    T load(P p) throws InterruptedException;
}
