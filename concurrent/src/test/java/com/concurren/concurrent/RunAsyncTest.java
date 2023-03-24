package com.concurren.concurrent;

import org.junit.jupiter.api.Test;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

/**
 * @author ycd0075
 * @date 2023-03-24 13:37
 *
 *runAsync()传入的任务要求是Runnable类型的
 *
 * public static CompletableFuture<Void> runAsync(Runnable runnable)
 *
 *
 * public static CompletableFuture<Void> runAsync(Runnable runnable, Executor executor)
 *
 *
 * 无返回值
 */
public class RunAsyncTest {

    @Test
    public void testRunasync_1(){

        CompletableFuture<Void> future = CompletableFuture.runAsync(()->{
            System.out.println("compute test");
        });
        System.out.println("get result: " + future.join());

    }


    @Test
    public void testRunasync_2(){

        CompletableFuture<Void> future = CompletableFuture.runAsync(()->{
            System.out.println("compute test");
        });
        try {
            System.out.println("get result: " + future.get());
        } catch (InterruptedException e) {
            e.printStackTrace();
        } catch (ExecutionException e) {
            e.printStackTrace();
        }

    }
}
