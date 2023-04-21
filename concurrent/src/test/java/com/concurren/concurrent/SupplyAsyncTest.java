package com.concurren.concurrent;

import com.concurren.concurrent.demo.MyReal;
import org.junit.jupiter.api.Test;

import java.util.concurrent.*;
import java.util.function.Supplier;

/**
 * @author ycd0075
 * @date 2023-03-24 10:58
 * <p>
 * <p>
 * supplyAsync：有返回值
 * <p>
 * <p>
 * <p>
 * public static <U> CompletableFuture<U> supplyAsync(Supplier<U> supplier)
 * 传入一个Supplier实例
 * 此时框架会默认使用ForkJoin的线程池来执行被提交的任务
 * <p>
 * <p>
 * public static <U> CompletableFuture<U> supplyAsync(Supplier<U> supplier, Executor executor)
 * <p>
 * 可以指定自定义的线程池，然后将任务提交给该线程池执行
 */
public class SupplyAsyncTest {


    Executor executor = new ThreadPoolExecutor(
            5,
            10,
            60,
            TimeUnit.MINUTES,
            new LinkedBlockingDeque<>(100),
            Executors.defaultThreadFactory(),
            new ThreadPoolExecutor.AbortPolicy());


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


    @Test
    public void supplyAsync_3() {
        MyReal myReal = new MyReal();

        Executor executor = Executors.newSingleThreadExecutor();

        CompletableFuture<String> future = CompletableFuture.supplyAsync(myReal::printName, executor);

        try {
            System.out.println(future.get());
        } catch (InterruptedException e) {
            e.printStackTrace();
        } catch (ExecutionException e) {
            e.printStackTrace();
        }
    }


    @Test
    public void supplyAsync_4() {
        MyReal myReal = new MyReal();

        CompletableFuture<String> future = CompletableFuture.supplyAsync(myReal::printName, executor);

        try {
            System.out.println(future.get());
        } catch (InterruptedException e) {
            e.printStackTrace();
        } catch (ExecutionException e) {
            e.printStackTrace();
        }
    }


    @Test
    public void supplyAsync_5() {
        CompletableFuture<String> future = CompletableFuture.supplyAsync(() -> {
            try {
                Thread.sleep(1000L);
                return "test";
            } catch (Exception e) {
                return "failed test";
            }
        });

        System.out.println(future.join());
    }


    /**
     * whenComplete：能感知异常，能感知结果，但没办法给返回值
     */
    @Test
    public void supplyAsync_6() {

        CompletableFuture<Integer> future = CompletableFuture.supplyAsync(() -> {
            System.out.println("当前线程" + Thread.currentThread().getId());
            int i = 10 / 0;
            System.out.println("运行结果：" + i);
            return i;
        }, executor).whenComplete((res, excption) -> {
            //whenComplete虽然能得到异常信息，但是没办法修改返回值
            System.out.println("异步任务成功完成...结果是：" + res + ";异常是：" + excption);
        });
    }

    /**
     * exceptionally：能感知异常，不能感知结果，能给返回值。相当于，如果出现异常就返回这个值
     */
    @Test
    public void supplyAsync_7() {

        CompletableFuture<Integer> future = CompletableFuture.supplyAsync(() -> {
            System.out.println("当前线程" + Thread.currentThread().getId());
            int i = 10 / 0;
            System.out.println("运行结果：" + i);
            return i;
        }, executor).whenComplete((res,excption)->{
            //whenComplete虽然能得到异常信息，但是没办法修改返回值
            System.out.println("异步任务成功完成...结果是："+res+";异常是："+excption);
        }).exceptionally(throwable -> {
            //exceptionally能感知异常，而且能返回一个默认值，相当于，如果出现异常就返回这个值
            return 10;
        });

    }

    /**
     * 有返回值
     * handle能拿到返回结果，也能得到异常信息，也能修改返回值
     */
    @Test
    public void supplyAsync_8() {

        CompletableFuture<Integer> future = CompletableFuture.supplyAsync(() -> {
            System.out.println("当前线程" + Thread.currentThread().getId());
            int i = 10 / 4;
            System.out.println("运行结果：" + i);
            return i;
        }, executor).handle((res,excption)->{
            if(excption!=null){
                return 0;
            }else {
                return res * 2;
            }
        });

    }

}
