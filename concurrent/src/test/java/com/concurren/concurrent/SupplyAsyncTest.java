package com.concurren.concurrent;

import com.concurren.concurrent.demo.MyReal;
import org.junit.jupiter.api.Test;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.function.Supplier;

/**
 * @author ycd0075
 * @date 2023-03-24 10:58
 *
 *
 * public static <U> CompletableFuture<U> supplyAsync(Supplier<U> supplier)
 * 传入一个Supplier实例
 * 此时框架会默认使用ForkJoin的线程池来执行被提交的任务
 *
 *
 * public static <U> CompletableFuture<U> supplyAsync(Supplier<U> supplier, Executor executor)
 *
 * 可以指定自定义的线程池，然后将任务提交给该线程池执行
 * ————————————————
 *
 *
 */
public class SupplyAsyncTest {

    @Test
    public void supplyAsync_0() {
        CompletableFuture<String> future = CompletableFuture.supplyAsync(() -> {
            try {
                Thread.sleep(1000L);
                return "test";
            } catch (Exception e) {
                return "failed test";
            }
        });

        try {
            System.out.println(future.get());
        } catch (InterruptedException e) {
            e.printStackTrace();
        } catch (ExecutionException e) {
            e.printStackTrace();
        }


    }


    @Test
    public void supplyAsync_1() {
        CompletableFuture<String> future = CompletableFuture.supplyAsync(getStringSupplier());

        try {
            System.out.println(future.get());
        } catch (InterruptedException e) {
            e.printStackTrace();
        } catch (ExecutionException e) {
            e.printStackTrace();
        }


    }


    @Test
    public void supplyAsync_2() {
        MyReal myReal = new MyReal();

        CompletableFuture<String> future = CompletableFuture.supplyAsync(myReal::printName);

        try {
            System.out.println(future.get());
        } catch (InterruptedException e) {
            e.printStackTrace();
        } catch (ExecutionException e) {
            e.printStackTrace();
        }


    }


    private Supplier<String> getStringSupplier() {
        return () -> {
            try {
                Thread.sleep(1000L);
                return "test";
            } catch (Exception e) {
                return "failed test";
            }
        };
    }





}
