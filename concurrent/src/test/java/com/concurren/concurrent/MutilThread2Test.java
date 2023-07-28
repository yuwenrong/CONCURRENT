package com.concurren.concurrent;

import com.concurren.concurrent.demo.MyTaskCallables;
import org.junit.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

/**
 * @author ycd0075
 * @date 2023-07-28 17:36
 */
public class MutilThread2Test {


    ExecutorService executor = new ThreadPoolExecutor(
            5,
            10,
            60,
            TimeUnit.MINUTES,
            new LinkedBlockingDeque<>(100),
            Executors.defaultThreadFactory(),
            new ThreadPoolExecutor.AbortPolicy());


    @Test
    public void testMutil2() throws InterruptedException {
        MyTaskCallables callable = new MyTaskCallables();

        List<MyTaskCallables> callables = new ArrayList<>();
        callables.add(callable);

        List<Future<String>> result = executor.invokeAll(callables, 3, TimeUnit.SECONDS);

    }
}
