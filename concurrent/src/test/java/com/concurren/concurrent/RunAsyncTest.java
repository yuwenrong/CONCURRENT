package com.concurren.concurrent;

import org.junit.jupiter.api.Test;

import java.util.concurrent.*;

/**
 * @author ycd0075
 * @date 2023-03-24 13:37
 * <p>
 * runAsync：无返回值
 * <p>
 * runAsync()传入的任务要求是Runnable类型的
 * <p>
 * public static CompletableFuture<Void> runAsync(Runnable runnable)
 * <p>
 * <p>
 * public static CompletableFuture<Void> runAsync(Runnable runnable, Executor executor)
 * <p>
 * <p>
 * 无返回值
 */
public class RunAsyncTest {


    Executor executor = new ThreadPoolExecutor(
            5,
            10,
            60,
            TimeUnit.MINUTES,
            new LinkedBlockingDeque<>(100),
            Executors.defaultThreadFactory(),
            new ThreadPoolExecutor.AbortPolicy());

    @Test
    private void testRunasync_1() {

        CompletableFuture<Void> future = CompletableFuture.runAsync(() -> {
            System.out.println("compute test");
        });
        System.out.println("get result: " + future.join());

    }


    @Test
    private void testRunasync_2() {

        CompletableFuture<Void> future = CompletableFuture.runAsync(() -> {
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


    @Test
    private void testRunasync_3() {
        CompletableFuture<Void> future = CompletableFuture.runAsync(() -> {
            System.out.println("compute test");
        }, executor);
    }
}
